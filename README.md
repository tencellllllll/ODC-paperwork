# ODC Paperwork

ODC Paperwork is a Minecraft 1.12.2 Forge addon foundation for a paperwork and
investigation gameplay system for OpenDataCenter.

## Current prototype

- **Graph report** and **log report** paper are separate items.
- A crafted **file folder** can be placed in the world and opened.
- The folder has 18 slots and accepts only the two report-paper items.
- Folder contents are saved with the world.
- All three items are listed in the **ODC Paperwork** creative tab.

The reports are currently placeholders: they do not yet contain live OpenDataCenter
graphs or logs, and there are no investors, investigators, rewards, or raids yet.
Those features need a versioned integration against OpenDataCenter's addon API.

## Build

- Minecraft 1.12.2
- Forge 14.23.5.2860
- Java 8
- Gradle 4.10.3

Run `./gradlew build` (Windows: `gradlew.bat build`) from the repository root.
The wrapper installs Gradle 4.10.3 automatically. The addon jar is written to
`build/libs/`.

Install the jar alongside OpenDataCenter and Forge in the same `mods` folder.
