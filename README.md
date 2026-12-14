# God Items — Fabric 1.21.11

Clean Fabric project for Minecraft Java Edition 1.21.11.

## Foundation added
- Ruby and Diamond Stick items.
- God Pickaxe with high mining speed and a large durability value.
- Ruby Block and a separate Obsidian Crafting Table block.
- Russian and English translations.
- GitHub Actions build workflow using Java 21.

## Not implemented yet
- Ruby ore generation in the Nether and its loot table.
- Custom textures and block/item models.
- XP-based repair for God Pickaxe.
- The Obsidian Crafting Table's dedicated server-side crafting screen.
- Restricting God-item recipes to that custom table only.
- God Pickaxe recipe (not added to the vanilla crafting table).

The Obsidian Crafting Table is currently a registered placeholder block and does not open a crafting interface. God-item recipes are intentionally omitted until the custom crafting system exists, so they cannot be crafted in a normal crafting table.

## Build
Requires Java 21 and Gradle 9.2.1. Run `gradle build`; the distributable JAR is placed in `build/libs/`.
