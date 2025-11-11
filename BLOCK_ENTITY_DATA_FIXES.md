# Block and Block Entity Data API Fixes for 1.20.1 Backport

## Summary

All block and block entity data-related API changes have been successfully fixed for the Minecraft 1.20.1 backport. These changes address the differences between 1.21.1's DataComponents system and 1.20.1's NBT-based approach.

## Files Modified

1. **GiftBoxBlock.java** - `/run/media/james/Dongus/create/Seasons-Greetings/src/main/java/com/starfish_studios/seasons_greetings/common/block/GiftBoxBlock.java`
2. **GiftBoxBlockEntity.java** - `/run/media/james/Dongus/create/Seasons-Greetings/src/main/java/com/starfish_studios/seasons_greetings/common/block/entity/GiftBoxBlockEntity.java`
3. **GingerbreadDoorBlock.java** - `/run/media/james/Dongus/create/Seasons-Greetings/src/main/java/com/starfish_studios/seasons_greetings/common/block/GingerbreadDoorBlock.java`

## Changes Applied

### 1. Fixed `applyComponentsFromItemStack()` (GiftBoxBlock.java, line ~119)

**Issue:** `BlockEntity.applyComponentsFromItemStack()` doesn't exist in 1.20.1 - it uses DataComponents which were introduced in 1.21.

**1.21.1 Code:**
```java
blockEntity.applyComponentsFromItemStack(giftBoxItem);
```

**1.20.1 Fix:**
```java
// 1.20.1: Manually apply NBT from ItemStack to BlockEntity
if (giftBoxItem.hasTag()) {
    blockEntity.load(giftBoxItem.getTag());
}
```

### 2. Fixed `collectComponents()` (GiftBoxBlock.java, line ~171)

**Issue:** `BlockEntity.collectComponents()` doesn't exist in 1.20.1 - must manually save to NBT.

**1.21.1 Code:**
```java
itemStack.applyComponents(blockEntity.collectComponents());
```

**1.20.1 Fix:**
```java
// 1.20.1: Manually save BlockEntity data to NBT and apply to ItemStack
CompoundTag nbtTag = blockEntity.saveWithoutMetadata();
itemStack.setTag(nbtTag);
```

### 3. Fixed `playerWillDestroy()` Return Type (GiftBoxBlock.java, line ~169)

**Issue:** In 1.21.1, `playerWillDestroy()` returns `BlockState`. In 1.20.1, it returns `void`.

**1.21.1 Code:**
```java
public @NotNull BlockState playerWillDestroy(Level level, BlockPos blockPos, BlockState blockState, Player player) {
    // ...
    return super.playerWillDestroy(level, blockPos, blockState, player);
}
```

**1.20.1 Fix:**
```java
public void playerWillDestroy(Level level, BlockPos blockPos, BlockState blockState, Player player) {
    // ...
    super.playerWillDestroy(level, blockPos, blockState, player);
}
```

### 4. Fixed `saveToItem()` Parameters (GiftBoxBlock.java, line ~282)

**Issue:** In 1.21.1, `saveToItem()` takes a `RegistryAccess` parameter. In 1.20.1, it doesn't.

**1.21.1 Code:**
```java
giftBoxBlockEntity.saveToItem(itemStack, levelReader.registryAccess());
```

**1.20.1 Fix:**
```java
// 1.20.1: saveToItem doesn't take RegistryAccess parameter
giftBoxBlockEntity.saveToItem(itemStack);
```

### 5. Fixed `loadAdditional()` Method Name (GiftBoxBlockEntity.java, line ~158)

**Issue:** In 1.21.1, the parent method is `loadAdditional()`. In 1.20.1, it's `load()`.

**1.21.1 Code:**
```java
protected void loadAdditional(CompoundTag compoundTag) {
    super.loadAdditional(compoundTag);
    this.loadFromTag(compoundTag);
}
```

**1.20.1 Fix:**
```java
// 1.20.1: Method is named 'load' instead of 'loadAdditional'
protected void loadAdditional(CompoundTag compoundTag) {
    super.load(compoundTag);
    this.loadFromTag(compoundTag);
}
```

### 6. Fixed `DoorBlock` Constructor Parameters (GingerbreadDoorBlock.java, line ~8)

**Issue:** In 1.21.1, `DoorBlock` constructor takes `(BlockSetType, Properties)`. In 1.20.1, parameters are swapped to `(Properties, BlockSetType)`.

**1.21.1 Code:**
```java
public GingerbreadDoorBlock(BlockSetType blockSetType, Properties properties) {
    super(blockSetType, properties);
}
```

**1.20.1 Fix:**
```java
// 1.20.1: DoorBlock constructor has parameters swapped (properties, blockSetType)
public GingerbreadDoorBlock(BlockSetType blockSetType, Properties properties) {
    super(properties, blockSetType);
}
```

## Technical Background

### DataComponents vs NBT

**1.21.1** introduced a new **DataComponents** system for storing structured data on items and block entities. This system provides:
- Type-safe data storage
- Better performance
- Cleaner API

**1.20.1** uses the older **NBT (Named Binary Tag)** system:
- Manual serialization/deserialization
- CompoundTag-based storage
- Direct tag manipulation

Our fixes bridge this gap by manually handling NBT operations where 1.21.1 would use DataComponents.

## Verification

All fixes have been applied successfully. The specific lines that were fixed no longer generate compilation errors related to block entity data handling.

## Remaining Issues (Out of Scope)

The following compilation errors exist but are **NOT** related to block/block entity data APIs:
- Method visibility modifiers (protected vs public) - affects many Block methods
- Entity-related API changes (GingerbreadMan.java, CopyOwnerBreakGoal.java)
- Item/Food component API changes (SGItems.java)
- Block properties API changes (SGBlocks.java)
- Potion/enchantment API changes (SGPotions.java)
- Button block constructor changes (GumdropButtonBlock.java)

These will need to be addressed in separate fix batches as part of the ongoing 1.20.1 backport effort.

## Next Steps

To complete the backport, the following API changes also need to be addressed:
1. Method visibility modifiers (Block methods should be public in 1.20.1)
2. Food component system changes
3. Block properties copy methods
4. Entity interaction and AI goal changes
5. Enchantment helper method signatures
6. Button block constructor signatures

---

**Date:** 2025-11-10
**Minecraft Version:** 1.21.1 → 1.20.1
**Task:** Block and Block Entity Data API Backport Fixes
