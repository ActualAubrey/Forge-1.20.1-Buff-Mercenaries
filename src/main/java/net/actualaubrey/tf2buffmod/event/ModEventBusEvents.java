package net.actualaubrey.tf2buffmod.event;

import net.actualaubrey.tf2buffmod.Tf2buffmod;
import net.actualaubrey.tf2buffmod.entity.ModEntities;
import net.actualaubrey.tf2buffmod.entity.custom.Engineer.EngineerEntity;
import net.actualaubrey.tf2buffmod.entity.custom.Soldier.SoldierEntity;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Tf2buffmod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModEventBusEvents {

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.ENGINEER.get(), EngineerEntity.createAttributes().build());
        event.put(ModEntities.SOLDIER.get(), SoldierEntity.createAttributes().build());
    }
}
