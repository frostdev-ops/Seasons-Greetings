package com.starfish_studios.seasons_greetings.registry;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.alchemy.PotionBrewing;
import net.minecraft.world.item.crafting.Ingredient;

/**
 * Potion registration for Seasons Greetings.
 *
 * NOTE: FabricBrewingRecipeRegistryBuilder is NOT available in Fabric API 0.92.6 (Minecraft 1.20.1).
 * It was introduced in April 2024, after 1.20.1 release.
 *
 * For Minecraft 1.20.1, use direct access to PotionBrewing (net.minecraft.world.item.alchemy.PotionBrewing)
 * which is access-widened by fabric-transitive-access-wideners-v1 module.
 *
 * Alternative methods (when implementing brewing recipes):
 * - PotionBrewing.addMix(Potion from, Item ingredient, Potion result) for potion-to-potion recipes
 * - Access PotionBrewing methods directly (they are made accessible via Fabric access wideners)
 */
public class SGPotions {
//    public static final Potion METAMORPHOSIS = register("metamorphosis", new Potion(new MobEffectInstance(SeasonsGreetingsEffects.METAMORPHOSIS, 200)));

    private static Potion register(String string, Potion potion) {
        return Registry.register(BuiltInRegistries.POTION, ResourceLocation.withDefaultNamespace(string), potion);
    }

    public static void registerPotions() {
        // When implementing brewing recipes for 1.20.1, use:
        // PotionBrewing.addMix(Potions.AWKWARD, Items.BLAZE_POWDER, METAMORPHOSIS);
        //
        // This is the 1.20.1-compatible approach before FabricBrewingRecipeRegistryBuilder existed.
    }
}
