package com.starfish_studios.seasons_greetings.common.conditions;

import com.google.gson.JsonObject;
import com.starfish_studios.seasons_greetings.SGConfig;
import com.starfish_studios.seasons_greetings.SeasonsGreetings;
import net.fabricmc.fabric.api.resource.conditions.v1.ConditionJsonProvider;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceConditions;
import net.minecraft.resources.ResourceLocation;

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
