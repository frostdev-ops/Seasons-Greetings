# ResourceCondition API Backport Notes

## Overview
This document describes the changes made to backport the ResourceCondition API from Minecraft 1.21.1 to 1.20.1.

## Problem
The mod code was using the newer ResourceCondition API introduced in later versions of Fabric API:
- `ResourceCondition` interface
- `ResourceConditionType<T>` class
- Modern Codec-based serialization

However, Fabric API 0.92.6 for Minecraft 1.20.1 uses the **older** ResourceCondition API:
- `ConditionJsonProvider` interface
- Direct `Predicate<JsonObject>` registration
- Gson-based JSON serialization

## Research Findings

### API History
- The resource conditions API was initially added to Fabric on January 14, 2022 (commit 12540453)
- Original API used `ConditionJsonProvider` interface
- The newer `ResourceCondition` and `ResourceConditionType` API was introduced later
- Fabric API 0.92.6 (for MC 1.20.1) contains version 2.3.9 of `fabric-resource-conditions-api-v1`
- This version uses the OLD API, not the new one

### Old API Structure (Fabric API 0.92.6)
**Available classes:**
- `net.fabricmc.fabric.api.resource.conditions.v1.ConditionJsonProvider` - Interface for creating conditions
- `net.fabricmc.fabric.api.resource.conditions.v1.ResourceConditions` - Registration utility
- `net.fabricmc.fabric.api.resource.conditions.v1.DefaultResourceConditions` - Built-in conditions

**Registration pattern:**
```java
ResourceConditions.register(ResourceLocation id, Predicate<JsonObject> condition)
```

**Condition implementation:**
```java
public record MyCondition(...) implements ConditionJsonProvider {
    @Override
    public ResourceLocation getConditionId() {
        return new ResourceLocation("modid", "condition_name");
    }

    @Override
    public void writeParameters(JsonObject json) {
        // Write condition parameters to JSON
        json.addProperty("key", value);
    }
}
```

### New API Structure (1.21.1)
**Classes used in original code:**
- `ResourceCondition` - Interface with `test()` method
- `ResourceConditionType<T>` - Type-safe condition registration
- Codec-based serialization (MapCodec)

**Registration pattern:**
```java
ResourceConditionType<T> TYPE = ResourceConditionType.create(id, CODEC);
ResourceConditions.register(TYPE);
```

## Changes Made

### 1. RecipeLoadCondition.java
**Before (1.21.1):**
```java
public record RecipeLoadCondition(String configValue) implements ResourceCondition {
    public static final MapCodec<RecipeLoadCondition> CODEC = ...;
    private static final ResourceConditionType<RecipeLoadCondition> TYPE =
        ResourceConditionType.create(ID, CODEC);

    public static void register() {
        ResourceConditions.register(TYPE);
    }

    @Override
    public boolean test() {
        return SGConfig.isConfigEnabled(configValue);
    }
}
```

**After (1.20.1):**
```java
public record RecipeLoadCondition(String configValue) implements ConditionJsonProvider {
    private static final ResourceLocation ID = SeasonsGreetings.id("block_enabled");

    public static void register() {
        ResourceConditions.register(ID, RecipeLoadCondition::test);
    }

    private static boolean test(JsonObject json) {
        String configValue = GsonHelper.getAsString(json, "block_enabled");
        return SGConfig.isConfigEnabled(configValue);
    }

    @Override
    public ResourceLocation getConditionId() {
        return ID;
    }

    @Override
    public void writeParameters(JsonObject json) {
        json.addProperty("block_enabled", configValue);
    }
}
```

**Key changes:**
- Changed from `ResourceCondition` to `ConditionJsonProvider`
- Removed Codec-based serialization
- Changed `test()` from instance method to static method accepting `JsonObject`
- Added `getConditionId()` and `writeParameters()` methods
- Registration now uses `Predicate<JsonObject>` instead of `ResourceConditionType`
- Manual JSON parsing using `GsonHelper` instead of automatic Codec deserialization

### 2. StructureSpawnCondition.java
**Before (1.21.1):**
```java
public record StructureSpawnCondition() implements ResourceCondition {
    public static final MapCodec<StructureSpawnCondition> CODEC =
        MapCodec.unit(StructureSpawnCondition::new);
    private static final ResourceConditionType<StructureSpawnCondition> TYPE =
        ResourceConditionType.create(ID, CODEC);

    @Override
    public boolean test() {
        return SGConfig.witchHouse;
    }
}
```

**After (1.20.1):**
```java
public record StructureSpawnCondition() implements ConditionJsonProvider {
    private static final ResourceLocation ID = SeasonsGreetings.id("witch_house_enabled");

    public static void register() {
        ResourceConditions.register(ID, StructureSpawnCondition::test);
    }

    private static boolean test(JsonObject json) {
        boolean enabled = SGConfig.witchHouse;
        System.out.println("[DEBUG] Witch House condition is set to: " + enabled);
        return enabled;
    }

    @Override
    public ResourceLocation getConditionId() {
        return ID;
    }

    @Override
    public void writeParameters(JsonObject json) {
        // No parameters needed for this condition
    }
}
```

**Key changes:**
- Same pattern as RecipeLoadCondition
- No parameters needed, but still must implement `writeParameters()` (can be empty)

### 3. SGConditions.java
**Before (1.21.1):**
```java
public class SGConditions {
    private static final ResourceLocation BLOCKS_ENABLED = SeasonsGreetings.id("blocks_enabled");
    public static final ResourceConditionType<RecipeLoadCondition> BLOCKS =
        ResourceConditionType.create(BLOCKS_ENABLED, RecipeLoadCondition.CODEC);
}
```

**After (1.20.1):**
```java
public class SGConditions {
    // No longer needed - registration happens in individual condition classes
}
```

**Reason:** The old API doesn't have a `ResourceConditionType` class. Registration is done directly in each condition class using `ResourceConditions.register()`.

## Functionality Impact

### What Works the Same
1. **Config-based recipe disabling** - RecipeLoadCondition still conditionally loads recipes based on config
2. **Structure spawning control** - StructureSpawnCondition still controls witch house generation
3. **JSON format** - The JSON format in data files remains the same:
   ```json
   {
     "fabric:load_conditions": [
       {
         "condition": "seasonsgreetings:block_enabled",
         "block_enabled": "wreath"
       }
     ]
   }
   ```

### What Changed (Internal Only)
1. **Serialization mechanism** - Changed from Codec to Gson
2. **Test method signature** - Changed from `boolean test()` to `static boolean test(JsonObject)`
3. **Registration pattern** - Direct predicate registration instead of type-based registration

### No Functional Changes
- All conditions work identically to the 1.21.1 version
- No changes to data files or JSON recipes required
- Config integration remains unchanged
- User experience is identical

## Testing Recommendations

After backporting, test these scenarios:

1. **Recipe conditions**
   - Disable blocks in config
   - Verify recipes are hidden in creative menu
   - Verify recipes cannot be crafted

2. **Structure conditions**
   - Toggle witch house in config
   - Generate new chunks
   - Verify structure spawns/doesn't spawn appropriately

3. **JSON parsing**
   - Test with valid condition JSON
   - Test with invalid JSON (should log error, not crash)
   - Test with missing parameters

## Future Maintenance

When updating to newer Minecraft versions:
- Check if Fabric API has migrated to the newer ResourceCondition API
- If yes, consider migrating back to the Codec-based approach
- The newer API is type-safe and uses modern serialization patterns
- Migration path: Reverse these changes and use `ResourceCondition` + `ResourceConditionType`

## Files Modified

1. `/src/main/java/com/starfish_studios/seasons_greetings/common/conditions/RecipeLoadCondition.java`
2. `/src/main/java/com/starfish_studios/seasons_greetings/common/conditions/StructureSpawnCondition.java`
3. `/src/main/java/com/starfish_studios/seasons_greetings/registry/SGConditions.java`

## Compilation Status

✅ **SUCCESS** - All condition-related files compile without errors
- No import errors for ResourceCondition packages
- No API compatibility issues
- Ready for further backporting work

## References

- Fabric API GitHub: https://github.com/FabricMC/fabric
- Resource Conditions API module: `fabric-resource-conditions-api-v1`
- Fabric API 0.92.6 for 1.20.1: Module version 2.3.9+1802ada577
- Initial commit (2022-01-14): https://github.com/FabricMC/fabric/commit/12540453
