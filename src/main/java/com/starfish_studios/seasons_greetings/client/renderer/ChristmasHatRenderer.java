package com.starfish_studios.seasons_greetings.client.renderer;

import com.starfish_studios.seasons_greetings.client.model.ChristmasHatModel;
import com.starfish_studios.seasons_greetings.client.renderer.layers.ChristmasHatOverlay;
import com.starfish_studios.seasons_greetings.common.item.ChristmasHatItem;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.NotNull;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.renderer.GeoArmorRenderer;

public class ChristmasHatRenderer extends GeoArmorRenderer<ChristmasHatItem> {

    public ChristmasHatRenderer() {
        super(new ChristmasHatModel());
        this.addRenderLayer(new ChristmasHatOverlay(this));
    }

    // Note: DyeableGeoArmorRenderer doesn't exist in GeckoLib 4.8.2
    // Dyeing functionality is handled by the base GeoArmorRenderer
    // which uses GeckoLibServices.Client.ITEM_RENDERING.getDyedItemColor()

    @Override
    public int getRenderColor(ChristmasHatItem animatable) {
        // Return white color by default
        return 0xFFFFFFFF;
    }

    @Override
    public void setupAnim(Entity entity, float f, float g, float h, float i, float j) {


    }
}
