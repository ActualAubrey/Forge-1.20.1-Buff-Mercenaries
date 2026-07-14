package net.actualaubrey.tf2buffmod.item;

import net.actualaubrey.tf2buffmod.Tf2buffmod;
import net.actualaubrey.tf2buffmod.entity.ModEntities;
import net.actualaubrey.tf2buffmod.sounds.ModSounds;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.RecordItem;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, Tf2buffmod.MOD_ID);

public static final RegistryObject<Item> SOLDIER_ITEM = ITEMS.register("soldier_item",
        () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ENGINEER_ITEM = ITEMS.register("engineer_item",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item>  TICK_TOCK_MUSIC_DISC = ITEMS.register("ticktock_music_disc",
            () -> new RecordItem(6, ModSounds.MUSICDISCSOUND, new Item.Properties().stacksTo(1), 500));

    public static final RegistryObject<Item> ENGINEER_SPAWN_EGG = ITEMS.register("engineer_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.ENGINEER, 0x9D312F , 0x363636,
                    new Item.Properties()));

    public static final RegistryObject<Item> SOLDIER_SPAWN_EGG = ITEMS.register("soldier_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.SOLDIER, 0xFF4040, 0x363636,
                    new Item.Properties()));

    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }
}