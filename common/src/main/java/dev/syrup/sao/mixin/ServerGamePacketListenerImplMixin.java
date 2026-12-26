package dev.syrup.sao.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerGamePacketListenerImpl.class)
abstract class ServerGamePacketListenerImplMixin {

    @Shadow
    public ServerPlayer player;

    @Unique
    private Operation<Void> sao$pendingSend;

    @Inject(method = "handlePlayerPositionChange", at = @At("HEAD"))
    private void sao$clearPendingSend(CallbackInfo ci) {
        this.sao$pendingSend = null;
    }

    // Vanilla decides using verticalCollisionBelow, but that stays false after a normal landing: the client already
    // stopped at the surface, so the server's copy of the move never collides. Hold the call and check for ourselves.
    @WrapOperation(
        method = "handlePlayerPositionChange",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/server/network/ServerGamePacketListenerImpl;forceSendPlayerSupportBlocks()V"
        )
    )
    private void sao$holdSupportBlockSend(ServerGamePacketListenerImpl instance, Operation<Void> original) {
        this.sao$pendingSend = original;
    }

    // Runs once the server has accepted the client's position. If the move is rejected, the held call is dropped.
    @Inject(
        method = "handlePlayerPositionChange",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/server/level/ServerPlayer;absSnapTo(DDDFF)V",
            shift = At.Shift.AFTER
        )
    )
    private void sao$checkAtAcceptedPosition(CallbackInfo ci) {
        Operation<Void> send = this.sao$pendingSend;
        this.sao$pendingSend = null;

        if (send != null && this.sao$isTrulyStandingOnAir()) {
            send.call((ServerGamePacketListenerImpl) (Object) this);
        }
    }

    @Unique
    private boolean sao$isTrulyStandingOnAir() {
        if (this.player.isRemoved() || !this.player.isAlive()) return false;
        if (this.player.getAbilities().flying
                || this.player.isFallFlying()
                || this.player.isPassenger()
                || this.player.onClimbable()
                || this.player.isInWater()
                || this.player.isInLava()) return false;

        AABB box = this.player.getBoundingBox();
        double insetX = Math.min(1.0E-4, (box.maxX - box.minX) * 0.25);
        double insetZ = Math.min(1.0E-4, (box.maxZ - box.minZ) * 0.25);

        // Keep this thin, so real ground just below a ghost carpet doesn't count as support.
        AABB blockArea = new AABB(
            box.minX + insetX, box.minY - 0.001, box.minZ + insetZ,
            box.maxX - insetX, box.minY + 1.0E-4, box.maxZ - insetZ
        );
        if (!this.player.level().noBlockCollision(this.player, blockArea)) return false;

        // Entities move, so the client may see them at a different height than the server does.
        AABB entityArea = blockArea.setMinY(box.minY - 0.5);
        if (!this.player.level().noEntityCollision(this.player, entityArea)) return false;

        // Pistons move too, and scaffolding only collides from above.
        int minX = Mth.floor(blockArea.minX);
        int maxX = Mth.floor(blockArea.maxX);
        int minZ = Mth.floor(blockArea.minZ);
        int maxZ = Mth.floor(blockArea.maxZ);
        int minY = Mth.floor(box.minY - 0.1);
        int maxY = Mth.floor(box.minY + 0.05);

        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        for (int x = minX; x <= maxX; x++) {
            for (int z = minZ; z <= maxZ; z++) {
                for (int y = minY; y <= maxY; y++) {
                    pos.set(x, y, z);
                    BlockState state = this.player.level().getBlockState(pos);
                    if (state.is(Blocks.MOVING_PISTON)
                            || state.is(Blocks.PISTON_HEAD)
                            || state.is(Blocks.SCAFFOLDING)) return false;
                }
            }
        }
        return true;
    }
}
