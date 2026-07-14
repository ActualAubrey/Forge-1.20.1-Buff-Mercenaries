package net.actualaubrey.tf2buffmod.item;

import net.actualaubrey.tf2buffmod.Tf2buffmod;
import net.actualaubrey.tf2buffmod.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Tf2buffmod.MOD_ID);

    public static final RegistryObject<CreativeModeTab> TF2_BUFF_TAB = CREATIVE_MODE_TABS.register("tf2_buff_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.SOLDIER_ITEM.get()))
                    .title(Component.translatable("creativetab.tf2_buff_tab"))
                    .displayItems((pParameters, pOutput) -> {

                        pOutput.accept(ModItems.SOLDIER_ITEM.get());
                        pOutput.accept(ModItems.ENGINEER_ITEM.get());

                        pOutput.accept(ModItems.TICK_TOCK_MUSIC_DISC.get());

                        pOutput.accept(ModItems.ENGINEER_SPAWN_EGG.get());
                        pOutput.accept(ModItems.SOLDIER_SPAWN_EGG.get());

                        pOutput.accept(ModBlocks.SOLDIER_BLOCK.get());
                        pOutput.accept(ModBlocks.ENGINEER_BLOCK.get());

                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
