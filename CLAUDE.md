# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

**Seasons Greetings** is a Fabric-based Minecraft mod that adds holiday-themed features and decorations to Minecraft. Developed by Starfish Studios, the mod includes custom blocks, items, entities, and world generation features.

**Current Status:** The mod is currently at version 1.21.1. **Primary Goal:** Backport this mod to Minecraft 1.20.1 while maintaining feature parity and code quality.

**Key Technologies:**
- Fabric Loader (>= 0.16.9)
- Fabric API (0.110.0+1.21.1)
- GeckoLib 4.7+ (for entity animations)
- MidnightLib 1.6.3+ (configuration system)
- Gradle with Fabric Loom (build system)
- Java 21 LTS (required)

**Licensing:**
- Resources (`src/main/resources/`): All Rights Reserved © 2024 Starfish Studios
- Code: MIT License © 2024 Starfish Studios

## Backporting to Minecraft 1.20.1

The primary goal of this project is to backport the Season's Greetings mod from 1.21.1 to 1.20.1. This is a significant undertaking due to changes between versions:

**Key Differences Between 1.21.1 and 1.20.1:**

1. **Dependency Versions:**
   - Fabric Loader version (0.16.9 → likely older version)
   - Fabric API version (0.110.0+1.21.1 → 0.91.x or similar for 1.20.1)
   - GeckoLib version (4.7 → 4.x compatible with 1.20.1)
   - MidnightLib version (1.6.3 → compatible with 1.20.1)

2. **API Changes:**
   - Registry systems may differ slightly
   - Event system changes in Fabric API
   - Block/item interfaces may have changed
   - Sound event registration patterns may differ

3. **Build Configuration:**
   - `gradle.properties` will need version updates
   - `build.gradle` may need adjustments for older Loom versions
   - Java version compatibility (1.21.1 requires Java 21, 1.20.1 may be compatible with Java 17+)

4. **Potential Compatibility Issues:**
   - Mixins may need adjustment due to obfuscation mapping differences
   - New APIs in 1.21.1 may not exist in 1.20.1 (e.g., cauldron fluids, new block entities)
   - GeckoLib animation system may have version-specific differences
   - World generation features may use new systems in 1.21.1

**Backporting Approach:**

1. Start by updating `gradle.properties` to target 1.20.1 versions
2. Update dependency versions in `gradle.properties`
3. Run `./gradlew build` to identify compilation errors
4. Fix code changes required by API differences (usually in registries, events, or mixin targets)
5. Test thoroughly with `./gradlew runClient` to ensure feature parity
6. Update CI/CD workflows if needed
7. Verify all features work: cauldrons, gifts, gingerbread man, effects, etc.

**Version String:** Current JAR output is `seasonsgreetings-1.0.2+fabric.1.21.1.jar`. After backporting, this should be updated to `seasonsgreetings-[version]+fabric.1.20.1.jar`.

## Build & Development Commands

```bash
# Build the mod JAR
./gradlew build

# Clean rebuild
./gradlew clean build

# Run Minecraft client with mod loaded (for testing)
./gradlew runClient

# Run Minecraft server with mod loaded
./gradlew runServer

# Generate sources for dependency exploration
./gradlew genSources

# Publish to local Maven repository
./gradlew publishToMavenLocal
```

**Build Output:** Currently outputs `build/libs/seasonsgreetings-[version]+fabric.1.21.1.jar` for the 1.21.1 version. After backporting to 1.20.1, this will change to `build/libs/seasonsgreetings-[version]+fabric.1.20.1.jar`.

## Project Structure & Architecture

### Source Organization

```
src/main/java/com/starfish_studios/seasons_greetings/
├── SeasonsGreetings.java          # Server/common entry point
├── SeasonsGreetingsClient.java    # Client-side initialization
├── SGConfig.java                  # MidnightLib configuration
├── registry/                      # Registration coordinator
│   ├── SGRegistry.java           # Main registry (coordinates all registrations)
│   ├── SGBlocks.java             # Block registration (~135 lines)
│   ├── SGItems.java              # Item registration (~179 lines)
│   ├── SGEntityType.java         # Custom entities
│   ├── SGBlockEntityType.java    # Block entities (tile entities)
│   ├── SGEffects.java            # Status effects (Cozy effect)
│   ├── SGParticles.java          # Particle effects
│   ├── SGSoundEvents.java        # Sound event registration
│   ├── SGPotions.java            # Potion registration
│   ├── SGMenus.java              # Container menus (GUI containers)
│   ├── SGCreativeTabs.java       # Creative inventory tabs
│   ├── SGTags.java               # Block/item tag registration
│   └── SGConditions.java         # Custom recipe conditions
├── common/                        # Server/client shared code
│   ├── block/                    # Custom block implementations
│   ├── block/entity/             # Block entity implementations
│   ├── entity/                   # Custom entity (Gingerbread Man)
│   ├── item/                     # Custom item implementations
│   ├── effects/                  # Status effect implementations
│   ├── crafting/                 # Custom recipe types
│   ├── inventory/                # Inventory-related code
│   └── conditions/               # Recipe condition implementations
├── client/                        # Client-only code
│   ├── SeasonsGreetingsClient.java
│   ├── gui/screens/              # Custom GUI screens
│   ├── model/                    # Entity models (GeckoLib)
│   ├── particles/                # Particle implementations
│   └── renderer/                 # Entity renderers and block render layers
├── event/                        # Event handlers
└── mixin/                        # Bytecode modifications
    ├── common/                   # 7 common-side mixins
    └── client/                   # 2 client-side mixins
```

### Key Registration Pattern

The `SGRegistry.java` file coordinates all registrations in a specific order:
1. Custom recipe conditions
2. Recipes
3. Status effects
4. Particles
5. Block entities
6. Menus
7. Sounds
8. Potions
9. Items
10. Creative tabs

This order matters for dependencies between systems.

### Resources Structure

```
src/main/resources/
├── fabric.mod.json                      # Mod metadata
├── seasonsgreetings.accesswidener       # Access widener (makes private methods/fields accessible)
├── seasonsgreetings.mixins.json         # Mixin configuration
├── assets/seasonsgreetings/             # Client-side assets
│   ├── animations/                      # GeckoLib keyframe animations
│   ├── blockstates/                     # Block state JSONs
│   ├── geo/                             # GeckoLib geometry models
│   ├── lang/                            # Translations (en_us, uk_ua)
│   ├── models/                          # Block and item models
│   ├── sounds/                          # Audio files
│   ├── sounds.json                      # Sound event definitions
│   └── textures/                        # Textures (blocks, items, entities, ui)
├── data/seasonsgreetings/               # Server-side data
│   ├── advancement/                     # Advancement definitions
│   ├── loot_table/                      # Loot table JSON files
│   ├── painting_variant/                # Custom painting variants
│   ├── recipe/                          # Crafting recipe JSONs
│   ├── structure/                       # Structure files (Witch House)
│   ├── tags/                            # Custom block/item tags
│   └── worldgen/                        # World generation configs
└── resourcepacks/snowier_snow/          # Built-in resource pack (toggleable)
```

## Core Systems & Concepts

### Entry Points

**Server/Common:** `SeasonsGreetings.java`
- Initializes MidnightConfig system
- Calls `SGRegistry.registerAll()` to coordinate all registrations
- Registers event handlers for cauldron and wreath interactions

**Client:** `SeasonsGreetingsClient.java`
- Registers entity renderers and block entity renderers
- Sets up custom GUI screens
- Configures block render layers (translucency, cutout)
- Registers particle effects
- Sets up item properties (predicates)
- Registers "Snowier Snow" built-in resource pack

### Mixin System

The mod uses 9 Bytecode mixins (Fabric Mixins):

**Common-side (7):**
- `AbstractCauldronBlockMixin` - Cauldron interaction mechanics (eggnog, hot cocoa, milk)
- `AbstractFurnaceBlockEntityMixin` - Furnace-related interactions
- `ItemEntityMixin` - Custom item behavior
- `LivingEntityMixin` - Entity-wide behavior modifications
- `ServerGamePacketListenerImplMixin` - Server packet handling
- `SnowballMixin` - Snowball behavior changes
- `SnowGolemMixin` - Snow golem mechanic modifications

**Client-side (2):**
- `SnowGolemModelMixin` - Model rendering modifications
- `SnowGolemRendererMixin` - Renderer behavior changes

Mixin configuration is in `seasonsgreetings.mixins.json`. All mixins must be properly scoped (server/client).

### Access Widener

The mod uses an access widener file (`seasonsgreetings.accesswidener`) to make 10 private Minecraft methods and fields accessible without mixins. This is enabled in `build.gradle`.

### Configuration System (MidnightLib)

Config is defined in `SGConfig.java` and uses MidnightLib:

**Categories:**
- `main` - General settings (warning pings, eggnog effects, gingerbread man behavior, snow golem customization)
- `content_toggles` - Feature toggles for each content type

**Important:** Content toggles require a world restart to take effect. When disabled, features are removed from creative tabs and recipes.

### GeckoLib Integration

GeckoLib is used for the **Gingerbread Man** entity:
- Geometry model: `assets/seasonsgreetings/geo/gingerbread_man.geo.json`
- Animations: `assets/seasonsgreetings/animations/gingerbread_man.animation.json`
- Model renderer: `SeasonsGreetingsClient.java` registers with GeckoLib
- Entity class has animation controller setup

### Custom Recipes & Crafting

**Custom Recipe Systems:**
- String Lights crafting (dynamic color variants)
- Gift Box dyeing (16 color variants)
- Standard shaped/shapeless recipes

**Recipe Conditions:** Custom conditions can be registered via `SGConditions.java` for conditional recipes.

## Major Features Implementation

### Blocks (135+ lines)

Registered in `SGBlocks.java` with implementations in `common/block/`:

- **Cauldron Types:** Milk, Hot Cocoa, Eggnog (custom cauldron fluids)
- **Lighting:** Christmas Lights (8 color variants)
- **Decoration:** Wreaths
- **Storage:** Gift Boxes (16 color variants, dyeable)
- **Gingerbread:** Door, Trapdoor, Bricks, Shingles, Slabs, Stairs
- **Snow:** Packed Snow, Bricks, Chiseled variants
- **Candy:** Peppermint, Chocolate, Icing, Gumdrops (blocks + stairs/slabs)
- **Icicles:** Decorative hanging blocks

### Items (179+ lines)

Registered in `SGItems.java`:

- **Equipment:** Christmas Hat (dyeable armor piece)
- **Food:** Fruitcake, Gingerbread Cookies, Chocolate bars
- **Drinks:** Hot Cocoa, Warm Milk, Eggnog (with potion effects)
- **Buckets:** Bucket variants for drinks
- **Spawners:** Gingerbread Man spawn egg

### Entities

**Gingerbread Man:**
- Animated with GeckoLib
- Custom AI goals and behavior
- Rendered with custom layer and model

### World Generation

- **Witch House structure** (toggleable via config)
- Uses Minecraft structure system

## Development Guidelines

### Java Version
- **Required:** Java 21 LTS
- Uses official Mojang mappings (no intermediary)

### Adding New Content

**Pattern for adding new blocks:**
1. Create block class in `common/block/`
2. Register in `SGBlocks.java`
3. Add `blockstate.json` in `assets/seasonsgreetings/blockstates/`
4. Add model JSONs in `assets/seasonsgreetings/models/block/`
5. Add textures in `assets/seasonsgreetings/textures/block/`
6. Update `assets/seasonsgreetings/lang/en_us.json` with translation key

**Pattern for adding new items:**
1. Create item implementation if custom behavior needed
2. Register in `SGItems.java`
3. Add model JSON in `assets/seasonsgreetings/models/item/`
4. Add texture in `assets/seasonsgreetings/textures/item/`
5. Update language file

### Translation Keys
- Block/item names: `block.seasonsgreetings.block_name` or `item.seasonsgreetings.item_name`
- Creative tabs: `itemGroup.seasonsgreetings.tab_name`
- Effects: `effect.seasonsgreetings.effect_name`
- Found in: `assets/seasonsgreetings/lang/en_us.json`

### Client-Server Split
- Use `@Environment(EnvType.CLIENT)` for client-only code
- Use `client/` package for client-only implementations
- Client initialization happens in `SeasonsGreetingsClient.java`

## CI/CD & Automation

**GitHub Actions:** `.github/workflows/build.yml`
- Triggers on push and pull requests
- Uses Java 21 (Microsoft distribution)
- Validates Gradle wrapper
- Builds and uploads artifacts from `build/libs/`

## Incompatibilities

The mod has known incompatibilities with:
- OptiFine
- OptiFabric

## Dependencies

### Current 1.21.1 Version

**Required:**
- Fabric Loader >= 0.16.9
- Fabric API >= 0.110.0+1.21.1
- GeckoLib >= 4.7
- Java >= 21

**Optional/Bundled:**
- MidnightLib (for config system)
- Mod Menu (for config GUI)

### Target 1.20.1 Version (Post-Backport)

The backported version will require updated dependencies compatible with Minecraft 1.20.1:

**Required:**
- Fabric Loader (compatible with 1.20.1, likely 0.15.x)
- Fabric API (compatible with 1.20.1, likely 0.91.x+1.20.1 or later)
- GeckoLib (4.x compatible with 1.20.1)
- Java >= 17 (may be compatible with older Java versions than 1.21.1)

**Optional/Bundled:**
- MidnightLib (1.20.1-compatible version)
- Mod Menu (1.20.1-compatible version)

## Common Development Scenarios

### Testing a block change
```bash
./gradlew runClient
# Client will load with your changes
```

### Debugging game logic
1. Run `./gradlew runClient` with debugger attached
2. Common entry points to breakpoint: `SeasonsGreetings.java`, event handlers, mixins

### Adding a custom sound
1. Add `.ogg` file to `assets/seasonsgreetings/sounds/`
2. Register in `SGSoundEvents.java`
3. Define in `assets/seasonsgreetings/sounds.json`
4. Use: `SoundEvent.createVariableRangeEvent(new ResourceLocation(...))`

### Modifying vanilla behavior
- Use event handlers in `event/` package first
- Resort to mixins only if events don't provide needed hooks
- Ensure mixins are properly scoped in `seasonsgreetings.mixins.json`

## Backporting Debugging & Notes

**When Backporting to 1.20.1:**

1. **Check Fabric API Migration Guide** - Fabric maintains deprecation warnings and migration guides between versions
2. **Common Breaking Changes to Watch For:**
   - `BlockRenderType` enum changes
   - `CreativeModeTabs` vs older creative tab system
   - Cauldron system (custom fluids may not be available in 1.20.1)
   - `BlockEntity` vs `BlockEntity` naming/structure
   - Particle system changes
   - Sound event registration patterns

3. **If Build Fails:**
   - Check the mixin targets in `seasonsgreetings.mixins.json` - these may reference obfuscated names that differ between versions
   - Access widener targets may change between versions
   - Verify all Fabric API imports still exist in the target version
   - Search for deprecation warnings to identify APIs that changed

4. **Testing Strategy:**
   - Test each major feature after backporting: blocks, items, entities, effects
   - Verify crafting recipes work
   - Test world generation (Witch House structure)
   - Ensure configuration system still works with MidnightLib
   - Check that animations work with the backported GeckoLib version

5. **Key Files to Watch During Backport:**
   - `gradle.properties` - must match 1.20.1 versions
   - `build.gradle` - loom version and configuration may need updates
   - `src/main/resources/fabric.mod.json` - version dependencies declared here
   - Any mixin .json files - targets may become invalid
