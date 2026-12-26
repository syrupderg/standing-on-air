# standing-on-air

Fixes 'Player standing on air - force-sending blocks below' message or MC-311727, checks support blocks after applying player movement.

This bug affects 26.3, 26.4 and 26.4.1. It first appeared in 26.3 Snapshot 10.

Server side only, client side is only required for singleplayer, not required for multiplayer.
Players do NOT need to install this mod in order to join servers that have this mod installed.

This mod works on Fabric, Quilt, NeoForge and Forge. The "universal" jar file works on all of them.

# Supported versions

✅ Supported

➖ NeoForge and Forge have no builds for this version

❌ Not supported, and not needed because these versions do not have this bug

## Releases

| Version | Fabric / Quilt | NeoForge / Forge |
|---|---|---|
| 26.4.1 | ✅ | ✅ |
| 26.4 | ✅ | ✅ |
| 26.3 | ✅ | ✅ |
| 26.2 and older | ❌ | ❌ |

## Snapshots, pre-releases and release candidates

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

# Plugin and data pack support

**Plugin (Paper, Spigot):** There is no plugin version, and this mod does not work as a plugin. A plugin would be possible, but Paper 26.3 and 26.4.1 already removed this log message, so it is not needed there.

**Data pack:** Not possible. The bug is in the server's movement code, and data packs cannot change that code or the server log.

# Installing

Download the mod file from the [Modrinth](https://modrinth.com/mod/standing-on-air) page, or from the [Releases](https://github.com/syrupderg/standing-on-air/releases) page. 

For the GitHub Releases page, check the "Latest" version and from the "Assets", find the file you need. You do not need to install the Source code files, only download the jar files you need.

Move the downloaded mod jar file to the "mods" folder of your server.

If your server is running, first stop it, move the mod file, then start the server again to make the mod work.