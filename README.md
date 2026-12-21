# Bundle Panel

[![CurseForge](https://img.shields.io/badge/CurseForge-f16436?style=for-the-badge&logo=curseforge&logoColor=white)](https://www.curseforge.com/minecraft/mc-mods/bundle-panel)
[![Modrinth](https://img.shields.io/badge/Modrinth-1bd96a?style=for-the-badge&logo=modrinth&logoColor=white)](https://modrinth.com/mod/bundle-panel)

Bundle Panel extracts [Better Client](https://github.com/pynickle/Better-Client)'s bundle management sidebar into a standalone, pure client-side mod. View, search, extract, and deposit items across every bundle in your survival inventory without opening them one by one — works on unmodified vanilla servers.

## Features

- **Merged & Grouped Views**: Switch between a single combined list of all carried bundle contents (**Merged view**) or per-bundle sections showing each bundle's styled name and fill percentage (**Grouped view**).
- **Live Search with IME Support**: Filter bundle contents in real time with a compact search box (right-click to clear), supporting full IME composition.
- **Direct Vanilla-Safe Transfers**: Extract or deposit single items, half stacks, full stacks, or all matching items using standard vanilla menu clicks — no server-side mod required.
- **Stable Grid While Holding Input**: Positions stay locked while you hold keys or mouse buttons for repeated clicks or scrolling, compacting cleanly once you release.
- **Responsive Layout**: Sits beside the survival inventory (re-centering automatically when the recipe book is closed), moves to the right when needed, or switches in place on narrow screens.
- **Silent Synthetic Clicks**: Suppresses repeated bundle audio spam during multi-click panel transfers while keeping normal manual clicks audible.
- **Zero Extra Dependencies**: Automatically remembers your expanded/collapsed state and view mode in `config/bundle_panel.json` without needing YACL or Mod Menu.

## Controls

| Action | Gesture |
| --- | --- |
| Extract a full stack to cursor | **Left-click** an item (empty cursor) |
| Extract half a stack to cursor | **Right-click** an item (empty cursor) |
| Extract 1 item to cursor | **Ctrl + Left-click** (empty or matching cursor) |
| Extract a stack to Main inventory | **Shift + Left-click** |
| Extract all matching items to Main inventory | **Ctrl + Shift + Left-click** |
| Extract 1 / 1 stack to Main inventory | **Shift + Scroll Down** / **Ctrl + Shift + Scroll Down** |
| Deposit 1 / 1 stack from Main inventory | **Shift + Scroll Up** / **Ctrl + Shift + Scroll Up** |
| Deposit carried stack / 1 carried item | **Left-click** / **Right-click** the panel with a carried item |
| Nest a carried bundle into a target bundle | **Left-click** a specific bundle's section in **Grouped view** |

## Installation

Install the JAR for your Minecraft version and loader on the client. Fabric also requires [Fabric API](https://modrinth.com/mod/fabric-api). Servers need no changes.

Your last expanded state and view mode are automatically saved in `config/bundle_panel.json`.

## Supported versions

| Minecraft | Branch | Version Line | Java | Gradle | Loaders |
| --- | --- | --- | --- | --- | --- |
| 26.4, 26.4.1 | `master` | `3.x.x` | 25 | 9.9.3 | Fabric, NeoForge |
| 26.2 | `mc-26.2` | `2.x.x` | 25 | 9.9.3 | Fabric, NeoForge |
| 26.1.2 | `mc-26.1.2` | `1.x.x` | 25 | 9.9.3 | Fabric, NeoForge |

## Development

Check out the branch for your Minecraft version and set `JAVA_HOME` to JDK 25. The Architectury build combines the shared code in `common` with each loader's entry point and resources.

```bash
./gradlew :common:test :fabric:build :neoforge:build
```

Find the production JARs in `fabric/build/libs` and `neoforge/build/libs`. Release tooling uses `bun install --frozen-lockfile` and `semantic-release`.

## License

[GNU Affero General Public License v3.0](LICENSE)
