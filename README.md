# Standing On Air

Fixes the 'Player standing on air - force-sending blocks below' log spam instead of just hiding it.

If you run a 26.3 or 26.4 server, you have probably seen a lot of this in your log:

```
Player Steve standing on air - force-sending blocks below
```

It's harmless, but it gets annoying. The server checks if a player is standing on something, but that check is often wrong, even when they are just walking on normal ground. When that happens, it logs the message and sends the blocks below the player again, up to once every 10 seconds for each player.

This mod fixes that check. If someone really is standing on a ghost block (a block they can see but the server can't), the server will still notice and correct it, so you may still see the message once in a while.

The bug is reported as MC-311727. It started in 26.3 Snapshot 10 and still happens in 26.4.1.

# Installing

Download the universal jar from [Modrinth](https://modrinth.com/mod/standing-on-air) or [GitHub](https://github.com/syrupderg/standing-on-air/releases/latest), put it in your server's `mods` folder and restart the server.

The same file works on Fabric, Quilt, NeoForge and Forge, and it doesn't need any other mods. If you use Fabric, make sure you have Fabric Loader 0.19.5 or newer.

Players don't need to install it to join your server. You only need it on your client if you want the fix in singleplayer.

# Supported versions

| Version | Fabric / Quilt | NeoForge / Forge |
|---|---|---|
| 26.4.1 | ✅ | ✅ |
| 26.4 | ✅ | ✅ |
| 26.3 | ✅ | ✅ |

26.2 and older don't have this bug, so you don't need the mod there.

<details>
<summary>Snapshots, pre-releases and release candidates</summary>

✅ Supported

➖ NeoForge and Forge have no builds for this version

❌ Not supported, and not needed because these versions do not have this bug

### 26.4.1

| Version | Fabric / Quilt | NeoForge / Forge |
|---|---|---|
| 26.4.1-rc-4 | ✅ | ➖ |
| 26.4.1-rc-3 | ✅ | ➖ |
| 26.4.1-rc-2 | ✅ | ➖ |
| 26.4.1-rc-1 | ✅ | ➖ |

### 26.4

| Version | Fabric / Quilt | NeoForge / Forge |
|---|---|---|
| 26.4-rc-2 | ✅ | ➖ |
| 26.4-rc-1 | ✅ | ➖ |
| 26.4-pre-3 | ✅ | ➖ |
| 26.4-pre-2 | ✅ | ➖ |
| 26.4-pre-1 | ✅ | ➖ |
| 26.4-snapshot-10 | ✅ | ➖ |
| 26.4-snapshot-9 | ✅ | ➖ |
| 26.4-snapshot-8 | ✅ | ➖ |
| 26.4-snapshot-7 | ✅ | ➖ |
| 26.4-snapshot-6 | ✅ | ➖ |
| 26.4-snapshot-5 | ✅ | ➖ |
| 26.4-snapshot-4 | ✅ | ➖ |
| 26.4-snapshot-3 | ✅ | ➖ |
| 26.4-snapshot-2 | ✅ | ➖ |
| 26.4-snapshot-1 | ✅ | ➖ |

### 26.3

| Version | Fabric / Quilt | NeoForge / Forge |
|---|---|---|
| 26.3-rc-3 | ✅ | ➖ |
| 26.3-rc-2 | ✅ | ➖ |
| 26.3-rc-1 | ✅ | ➖ |
| 26.3-pre-3 | ✅ | ➖ |
| 26.3-pre-2 | ✅ | ➖ |
| 26.3-pre-1 | ✅ | ➖ |
| 26.3-snapshot-10 | ✅ | ➖ |
| 26.3-snapshot-9 | ❌ | ❌ |
| 26.3-snapshot-8 | ❌ | ❌ |
| 26.3-snapshot-7 | ❌ | ❌ |
| 26.3-snapshot-6 | ❌ | ❌ |
| 26.3-snapshot-5 | ❌ | ❌ |
| 26.3-snapshot-4 | ❌ | ❌ |
| 26.3-snapshot-3 | ❌ | ❌ |
| 26.3-snapshot-2 | ❌ | ❌ |
| 26.3-snapshot-1 | ❌ | ❌ |

</details>

# Good to know

- Ghost blocks in water, in lava and on ladders are not corrected.
- There is no plugin version. Paper 26.3 and 26.4.1 already removed this message, so you don't need it there.
- A data pack can't fix this, because the bug is in the server's movement code.

# Something not working?

Feel free to [open an issue](https://github.com/syrupderg/standing-on-air/issues). It helps if you include your Minecraft version, your mod loader and the log.
