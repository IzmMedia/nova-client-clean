# NOVA CLIENT — Fabric 1.21.11

A client-side HUD/menu starter for Minecraft 1.21.11. Right Shift opens the NOVA menu.

## HUD modules in this source
- NOVA label, FPS, ping, Türkiye time, coordinates, server address and online count
- Armor durability, 9-slot hotbar, inventory item preview
- Spotify status placeholder and administrator-watch status placeholder
- Basic HUD visibility/background/opacity/scale controls

## Important limitations
- TPS cannot be read reliably from an arbitrary vanilla server. It is shown as N/A unless a compatible server-side integration is added.
- Minecraft clients cannot reliably know whether a moderator is secretly spectating. The watch indicator therefore says “Bilinmiyor”; it does not pretend to detect staff.
- Spotify track metadata needs a Spotify OAuth/API integration and user consent. This starter displays a connection-needed status, not a fabricated track.
- Settings in this starter are runtime-only and reset when the game restarts. Persistent config, draggable HUD editor, Spotify OAuth, and real server TPS integration are follow-up work.
- This project does not grant OP/GM or bypass server permissions. Server admin powers must be granted server-side.

## Build without installing tools locally (GitHub Actions)
1. Create a new public or private GitHub repository.
2. Upload the contents of this folder, including the hidden `.github` folder.
3. Open the repository's **Actions** tab and enable workflows if prompted.
4. Select **Build NOVA CLIENT** and click **Run workflow** (or push a commit to `main`).
5. When the run succeeds, open it and download the **NOVA-CLIENT-1.21.11** artifact.
6. Extract the downloaded artifact ZIP and put the JAR into the `mods` folder of your Minecraft 1.21.11 Fabric profile. Install Fabric API in that same profile.

The build has not been verified in this environment. If Actions fails, copy the first red error block from the log so the dependency/API issue can be fixed.
