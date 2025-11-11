package com.starfish_studios.seasons_greetings.registry;

import com.starfish_studios.seasons_greetings.SeasonsGreetings;
import com.starfish_studios.seasons_greetings.common.block.*;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

public class SGBlocks {

    // WHITE, LIGHT GRAY, GRAY, BLACK, BROWN, RED, ORANGE, YELLOW, LIME, GREEN, CYAN, LIGHT BLUE, BLUE, PURPLE, MAGENTA, PINK

    public static final Block MILK_CAULDRON = registerBlock("milk_cauldron", new MilkCauldronBlock(Block.Properties.copy(Blocks.CAULDRON)));
    public static final Block HOT_COCOA_CAULDRON = registerBlock("hot_cocoa_cauldron", new HotCocoaCauldronBlock(Block.Properties.copy(Blocks.CAULDRON)));
    public static final Block EGGNOG_CAULDRON = registerBlock("eggnog_cauldron", new EggnogCauldronBlock(Block.Properties.copy(Blocks.CAULDRON)));

    public static final Block WREATH = registerBlock("wreath", new WreathBlock(Block.Properties.of().instabreak().noCollission().noOcclusion().sound(SoundType.AZALEA_LEAVES).lightLevel(WreathBlock.litBlockEmission(10))));

    public static final BlockBehaviour.Properties lightProperties = Block.Properties.of().sound(SoundType.STONE).instabreak().noCollission().noOcclusion().emissiveRendering((state, world, pos) -> true).lightLevel(WrappedBlock.emission(10));
    public static final Block WHITE_LIGHTS = registerBlock("white_lights", new WrappedBlock(lightProperties));
    public static final Block RED_LIGHTS = registerBlock("red_lights", new WrappedBlock(lightProperties));
    public static final Block ORANGE_LIGHTS = registerBlock("orange_lights", new WrappedBlock(lightProperties));
    public static final Block YELLOW_LIGHTS = registerBlock("yellow_lights", new WrappedBlock(lightProperties));
    public static final Block GREEN_LIGHTS = registerBlock("green_lights", new WrappedBlock(lightProperties));
    public static final Block BLUE_LIGHTS = registerBlock("blue_lights", new WrappedBlock(lightProperties));
    public static final Block PURPLE_LIGHTS = registerBlock("purple_lights", new WrappedBlock(lightProperties));
    public static final Block MULTICOLOR_LIGHTS = registerBlock("multicolor_lights", new WrappedBlock(lightProperties));

    // Snow Block Set: Packed Snow, Snow Bricks, Snow Brick Stairs, Snow Brick Slabs

    public static final BlockBehaviour.Properties snowProperties = Block.Properties.of().strength(0.2F).sound(SGSoundEvents.PACKED_SNOW);
    public static final Block PACKED_SNOW = registerBlock("packed_snow", new Block(snowProperties));
    public static final Block SNOW_BRICKS = registerBlock("snow_bricks", new Block(snowProperties));
    public static final Block SNOW_BRICK_STAIRS = registerBlock("snow_brick_stairs", new StairBlock(SNOW_BRICKS.defaultBlockState(), snowProperties));
    public static final Block SNOW_BRICK_SLAB = registerBlock("snow_brick_slab", new SlabBlock(snowProperties));
    public static final Block CHISELED_SNOW = registerBlock("chiseled_snow", new Block(snowProperties));

    public static final Block ICICLE = registerBlock("icicle", new IcicleBlock(BlockBehaviour.Properties.of()
            .mapColor(MapColor.ICE)
            .noOcclusion()
            .sound(SoundType.GLASS)
            .randomTicks()
            .strength(1.5F, 3.0F)
            .dynamicShape()
            .offsetType(BlockBehaviour.OffsetType.XZ)
            .pushReaction(PushReaction.DESTROY)));


    // region Gingerbread House Blocks

    // Gingerbread Block Set: Gingerbread, Gingerbread Stairs, Gingerbread Slabs, Gingerbread Bricks, Gingerbread Brick Stairs, Gingerbread Brick Slabs,
    // Gingerbread Shingles, Gingerbread Shingle Stairs, Gingerbread Shingle Slabs, and Gingerbread Doors.

    public static final Block.Properties gingerbreadProperties = Block.Properties.of().strength(0.3F).sound(SoundType.WOOL);
    public static final Block GINGERBREAD_BLOCK = registerBlock("gingerbread_block", new Block(gingerbreadProperties));
    public static final Block GINGERBREAD_STAIRS = registerBlock("gingerbread_stairs", new StairBlock(GINGERBREAD_BLOCK.defaultBlockState(), gingerbreadProperties));
    public static final Block GINGERBREAD_SLAB = registerBlock("gingerbread_slab", new SlabBlock(gingerbreadProperties));
    public static final Block GINGERBREAD_BRICKS = registerBlock("gingerbread_bricks", new Block(gingerbreadProperties));
    public static final Block GINGERBREAD_BRICK_STAIRS = registerBlock("gingerbread_brick_stairs", new StairBlock(GINGERBREAD_BRICKS.defaultBlockState(), gingerbreadProperties));
    public static final Block GINGERBREAD_BRICK_SLAB = registerBlock("gingerbread_brick_slab", new SlabBlock(gingerbreadProperties));
    public static final Block GINGERBREAD_SHINGLES = registerBlock("gingerbread_shingles", new Block(gingerbreadProperties));
    public static final Block GINGERBREAD_SHINGLE_STAIRS = registerBlock("gingerbread_shingle_stairs", new StairBlock(GINGERBREAD_SHINGLES.defaultBlockState(), gingerbreadProperties));
    public static final Block GINGERBREAD_SHINGLE_SLAB = registerBlock("gingerbread_shingle_slab", new SlabBlock(gingerbreadProperties));
    public static final Block GINGERBREAD_DOOR = registerBlock("gingerbread_door", new DoorBlock(gingerbreadProperties.noOcclusion().pushReaction(PushReaction.DESTROY), BlockSetType.OAK));
    public static final Block GINGERBREAD_TRAPDOOR = registerBlock("gingerbread_trapdoor", new TrapDoorBlock(gingerbreadProperties.noOcclusion().pushReaction(PushReaction.DESTROY), BlockSetType.OAK));

    public static final BlockBehaviour.Properties icingProperties = Block.Properties.of().strength(0.3F).sound(SGSoundEvents.CANDY_BLOCK);
    public static final Block ICING_BLOCK = registerBlock("icing_block", new Block(icingProperties));
    public static final Block ICING_STAIRS = registerBlock("icing_stairs", new StairBlock(ICING_BLOCK.defaultBlockState(), icingProperties));
    public static final Block ICING_SLAB = registerBlock("icing_slab", new SlabBlock(icingProperties));
    public static final Block ICING = registerBlock("icing", new IcingBlock(icingProperties.noOcclusion().instabreak()));

    public static final BlockBehaviour.Properties chocolateProperties = Block.Properties.of().strength(0.3F).sound(SGSoundEvents.CANDY_BLOCK);
    public static final Block CHOCOLATE_BLOCK = registerBlock("chocolate_block", new Block(chocolateProperties));
    public static final Block CHOCOLATE_STAIRS = registerBlock("chocolate_stairs", new StairBlock(CHOCOLATE_BLOCK.defaultBlockState(), chocolateProperties));
    public static final Block CHOCOLATE_SLAB = registerBlock("chocolate_slab", new SlabBlock(chocolateProperties));

    // Peppermint Block Set: Peppermint Block, Peppermint Stairs, Peppermint Slabs

    public static final BlockBehaviour.Properties peppermintProperties = Block.Properties.of().strength(0.5F).sound(SoundType.STONE);
    public static final Block PEPPERMINT_BLOCK = registerBlock("peppermint_block", new RotatedPillarBlock(peppermintProperties));
    public static final Block PEPPERMINT_STAIRS = registerBlock("peppermint_stairs", new StairBlock(PEPPERMINT_BLOCK.defaultBlockState(), peppermintProperties));
    public static final Block PEPPERMINT_SLAB = registerBlock("peppermint_slab", new SlabBlock(peppermintProperties));

    // Gumdrop Blocks: Red, Orange, Yellow, Green, Purple

    public static final BlockBehaviour.Properties gumdropProperties = Block.Properties.of().strength(0.3F).sound(SGSoundEvents.CANDY_BLOCK).speedFactor(0.6F);
    public static final Block RED_GUMDROP_BLOCK = registerBlock("red_gumdrop_block", new GumdropBlock(gumdropProperties));
    public static final Block ORANGE_GUMDROP_BLOCK = registerBlock("orange_gumdrop_block", new GumdropBlock(gumdropProperties));
    public static final Block YELLOW_GUMDROP_BLOCK = registerBlock("yellow_gumdrop_block", new GumdropBlock(gumdropProperties));
    public static final Block GREEN_GUMDROP_BLOCK = registerBlock("green_gumdrop_block", new GumdropBlock(gumdropProperties));
    public static final Block PURPLE_GUMDROP_BLOCK = registerBlock("purple_gumdrop_block", new GumdropBlock(gumdropProperties));

    public static final Block RED_GUMDROP_BUTTON = registerBlock("red_gumdrop_button", new GumdropButtonBlock(BlockSetType.OAK, 60, gumdropProperties.instabreak()));
    public static final Block ORANGE_GUMDROP_BUTTON = registerBlock("orange_gumdrop_button", new GumdropButtonBlock(BlockSetType.OAK, 60, gumdropProperties.instabreak()));
    public static final Block YELLOW_GUMDROP_BUTTON = registerBlock("yellow_gumdrop_button", new GumdropButtonBlock(BlockSetType.OAK, 60, gumdropProperties.instabreak()));
    public static final Block GREEN_GUMDROP_BUTTON = registerBlock("green_gumdrop_button", new GumdropButtonBlock(BlockSetType.OAK, 60, gumdropProperties.instabreak()));
    public static final Block PURPLE_GUMDROP_BUTTON = registerBlock("purple_gumdrop_button", new GumdropButtonBlock(BlockSetType.OAK, 60, gumdropProperties.instabreak()));

    // endregion

    // region Gifts

    public static final Block.Properties giftBoxProperties = Block.Properties.of().pushReaction(PushReaction.DESTROY).instabreak().noOcclusion().sound(SGSoundEvents.GIFT_BOX);
    public static final Block WHITE_GIFT_BOX = registerBlock("white_gift_box", new GiftBoxBlock(DyeColor.WHITE, giftBoxProperties));
    public static final Block LIGHT_GRAY_GIFT_BOX = registerBlock("light_gray_gift_box", new GiftBoxBlock(DyeColor.LIGHT_GRAY, giftBoxProperties));
    public static final Block GRAY_GIFT_BOX = registerBlock("gray_gift_box", new GiftBoxBlock(DyeColor.GRAY, giftBoxProperties));
    public static final Block BLACK_GIFT_BOX = registerBlock("black_gift_box", new GiftBoxBlock(DyeColor.BLACK, giftBoxProperties));
    public static final Block BROWN_GIFT_BOX = registerBlock("brown_gift_box", new GiftBoxBlock(DyeColor.BROWN, giftBoxProperties));
    public static final Block RED_GIFT_BOX = registerBlock("red_gift_box", new GiftBoxBlock(DyeColor.RED, giftBoxProperties));
    public static final Block ORANGE_GIFT_BOX = registerBlock("orange_gift_box", new GiftBoxBlock(DyeColor.ORANGE, giftBoxProperties));
    public static final Block YELLOW_GIFT_BOX = registerBlock("yellow_gift_box", new GiftBoxBlock(DyeColor.YELLOW, giftBoxProperties));
    public static final Block LIME_GIFT_BOX = registerBlock("lime_gift_box", new GiftBoxBlock(DyeColor.LIME, giftBoxProperties));
    public static final Block GREEN_GIFT_BOX = registerBlock("green_gift_box", new GiftBoxBlock(DyeColor.GREEN, giftBoxProperties));
    public static final Block CYAN_GIFT_BOX = registerBlock("cyan_gift_box", new GiftBoxBlock(DyeColor.CYAN, giftBoxProperties));
    public static final Block LIGHT_BLUE_GIFT_BOX = registerBlock("light_blue_gift_box", new GiftBoxBlock(DyeColor.LIGHT_BLUE, giftBoxProperties));
    public static final Block BLUE_GIFT_BOX = registerBlock("blue_gift_box", new GiftBoxBlock(DyeColor.BLUE, giftBoxProperties));
    public static final Block PURPLE_GIFT_BOX = registerBlock("purple_gift_box", new GiftBoxBlock(DyeColor.PURPLE, giftBoxProperties));
    public static final Block MAGENTA_GIFT_BOX = registerBlock("magenta_gift_box", new GiftBoxBlock(DyeColor.MAGENTA, giftBoxProperties));
    public static final Block PINK_GIFT_BOX = registerBlock("pink_gift_box", new GiftBoxBlock(DyeColor.PINK, giftBoxProperties));

    // endregion

    // Registry

    @SuppressWarnings("all")
    private static Block registerBlock(String id, Block block) {
//        System.out.println(SeasonsGreetings.id(id));
        return Registry.register(BuiltInRegistries.BLOCK, SeasonsGreetings.id(id), block);
    }
}