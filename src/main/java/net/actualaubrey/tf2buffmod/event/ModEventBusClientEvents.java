package net.actualaubrey.tf2buffmod.event;

import net.actualaubrey.tf2buffmod.Tf2buffmod;
import net.actualaubrey.tf2buffmod.entity.custom.BottleProjectile.BottleProjectileModel;
import net.actualaubrey.tf2buffmod.entity.custom.Engineer.EngineerModel;
import net.actualaubrey.tf2buffmod.entity.client.ModModelLayers;
import net.actualaubrey.tf2buffmod.entity.custom.Soldier.SoldierModel;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Tf2buffmod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ModEventBusClientEvents {

    @SubscribeEvent
    public static void registerLayer(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(ModModelLayers.ENGINEER_LAYER, EngineerModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayers.SOLDIER_LAYER, SoldierModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayers.BOTTLE_LAYER, BottleProjectileModel::createBodyLayer);
    }

}
