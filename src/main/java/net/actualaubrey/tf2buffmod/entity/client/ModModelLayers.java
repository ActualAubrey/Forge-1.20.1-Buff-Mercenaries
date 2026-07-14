package net.actualaubrey.tf2buffmod.entity.client;

import net.actualaubrey.tf2buffmod.Tf2buffmod;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.ResourceLocation;

public class ModModelLayers {
    public static final ModelLayerLocation ENGINEER_LAYER = new ModelLayerLocation(
          new ResourceLocation(Tf2buffmod.MOD_ID, "engineer_layer"), "main");

    public static final ModelLayerLocation SOLDIER_LAYER = new ModelLayerLocation(
            new ResourceLocation(Tf2buffmod.MOD_ID, "soldier_layer"), "main");

    public static final ModelLayerLocation BOTTLE_LAYER = new ModelLayerLocation(
            new ResourceLocation(Tf2buffmod.MOD_ID, "bottle_layer"), "main");

}
