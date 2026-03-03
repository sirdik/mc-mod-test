# MC Mod Test

A Minecraft Fabric mod for MC 1.21.4 that adds a **Ruby** material with a full set of tools, weapons, armor, and world-generated ore.

Built as a learning project to explore Fabric mod development.

## Features

### Items
| Item | Description |
|---|---|
| Ruby | Gem crafted from 9 rubies compacted into a block, or mined from Ruby Ore |
| Ruby Block | Decorative/storage block, crafted from 9 Rubies |

### Tools & Weapons
| Item | Stats |
|---|---|
| Ruby Sword | +3.0 attack damage, -2.4 attack speed |
| Ruby Pickaxe | +1.0 attack damage, -2.8 attack speed |
| Ruby Axe | +6.0 attack damage, -3.1 attack speed |
| Ruby Shovel | +1.5 attack damage, -3.0 attack speed |
| Ruby Hoe | -2.0 attack damage, -1.0 attack speed |

Tool material: 800 durability, 7.0 mining speed, 2.5 attack damage bonus, 12 enchantability. Mining level equivalent to iron.

### Armor
| Item | Defense |
|---|---|
| Ruby Helmet | +3 |
| Ruby Chestplate | +7 |
| Ruby Leggings | +5 |
| Ruby Boots | +3 |

Armor material: 15 base durability, 1.0 toughness, 12 enchantability. Repaired with Rubies.

### World Generation
- **Ruby Ore** generates in the Overworld at Y 0–16
- Vein size: up to 8 blocks
- 8 attempts per chunk
- Replaces stone, deepslate, andesite, diorite, granite (standard stone ore replaceables)
- Requires iron-tier pickaxe or better to mine

## Crafting Recipes

**Ruby** — smelt or craft from a Ruby Block (1 block → 9 rubies)

**Ruby Block** — 3×3 grid of Rubies

**Ruby Sword**
```
R
R
S
```

**Ruby Pickaxe**
```
RRR
 S
 S
```

**Ruby Axe**
```
RR
RS
 S
```

**Ruby Shovel**
```
R
S
S
```

**Ruby Hoe**
```
RR
 S
 S
```

**Ruby Helmet**
```
RRR
R R
```

**Ruby Chestplate**
```
R R
RRR
RRR
```

**Ruby Leggings**
```
RRR
R R
R R
```

**Ruby Boots**
```
R R
R R
```

*(R = Ruby, S = Stick)*

## Setup & Building

### Requirements
- Java 21 (Eclipse Adoptium recommended)
- Gradle (wrapper included, uses 9.3.1)
- Internet connection (to download Minecraft assets on first run)

### Run in development
```bash
./gradlew runClient
```

### Build
```bash
./gradlew build
```

Output JAR is placed in `build/libs/`.

## Dependencies

| Dependency | Version |
|---|---|
| Minecraft | 1.21.4 |
| Fabric Loader | 0.18.4 |
| Fabric API | 0.119.4+1.21.4 |
| Yarn Mappings | 1.21.4+build.8 |
| Fabric Loom | 1.15.4 |

## Project Structure

```
src/
  main/
    java/com/example/mcmodtest/
      McModTest.java          # Mod entrypoint, creative tab registration
      ModItems.java           # Item & armor material registration
      ModBlocks.java          # Block registration
      ModWorldGeneration.java # Ore world gen registration
    resources/
      assets/mc-mod-test/
        equipment/            # Worn armor texture definitions (1.21.4+)
        items/                # Item definition JSONs
        models/               # Item & block model JSONs
        textures/             # Item, block, and armor textures
        lang/en_us.json
      data/mc-mod-test/
        recipe/               # Crafting recipes
        tags/                 # Item & block tags
        worldgen/             # Ore generation feature & placement
  client/
    java/.../McModTestClient.java
```

## License

MIT
