package com.starfish_studios.seasons_greetings.common.block;

import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.state.properties.BlockSetType;

public class GingerbreadDoorBlock extends DoorBlock {
    // 1.20.1: DoorBlock constructor has parameters swapped (properties, blockSetType)
    public GingerbreadDoorBlock(BlockSetType blockSetType, Properties properties) {
        super(properties, blockSetType);
    }
}
