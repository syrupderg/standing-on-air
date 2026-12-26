# standing-on-air

Fixes 'Player standing on air - force-sending blocks below' message or MC-311727, checks support blocks after applying player movement.

This bug affects 26.3, 26.4 and 26.4.1, and the same mod file works on all of them (and on 26.3 Pre-Release 2 up to the release candidates on Fabric/Quilt).

Server side only, client side is only required for singleplayer, not required for multiplayer.
Players do NOT need to install this mod in order to join servers that have this mod installed.

This mod works on Fabric, Quilt, NeoForge and Forge. The "universal" jar file works on all of them.

# Plugin and data pack support

**Plugin (Paper, Spigot):** There is no plugin version, and this mod does not work as a plugin. A plugin would be possible, but Paper 26.3 and 26.4.1 already removed this log message, so it is not needed there.

**Data pack:** Not possible. The bug is in the server's movement code, and data packs cannot change that code or the server log.

# Installing

Download the mod file from the [Modrinth](https://modrinth.com/mod/standing-on-air) page, or from the [Releases](https://github.com/syrupderg/standing-on-air/releases) page. 

For the GitHub Releases page, check the "Latest" version and from the "Assets", find the file you need. You do not need to install the Source code files, only download the jar files you need.

Move the downloaded mod jar file to the "mods" folder of your server.

If your server is running, first stop it, move the mod file, then start the server again to make the mod work.