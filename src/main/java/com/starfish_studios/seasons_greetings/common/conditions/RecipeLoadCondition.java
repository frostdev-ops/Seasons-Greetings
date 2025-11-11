package com.starfish_studios.seasons_greetings.common.conditions;

import com.google.gson.JsonObject;
import com.starfish_studios.seasons_greetings.SGConfig;
import com.starfish_studios.seasons_greetings.SeasonsGreetings;
import net.fabricmc.fabric.api.resource.conditions.v1.ConditionJsonProvider;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceConditions;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;

// This resource condition is used by the config, via MidnightLib, to check if blocks are enabled in the config.
// If they are not, it will disable their recipes alongside MidnightLib hiding them from the creative tab.
// It's not a full implementation of disabling blocks since they can't be "unregistered", but it's a workaround.
// In Forge, this should utilize IConditions instead.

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
