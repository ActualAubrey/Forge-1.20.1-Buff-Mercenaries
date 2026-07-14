package net.actualaubrey.tf2buffmod;

import com.mojang.logging.LogUtils;
import net.actualaubrey.tf2buffmod.block.ModBlocks;
import net.actualaubrey.tf2buffmod.config.Tf2BuffModClientConfigs;
import net.actualaubrey.tf2buffmod.config.Tf2BuffModCommonConfigs;
import net.actualaubrey.tf2buffmod.entity.ModEntities;
import net.actualaubrey.tf2buffmod.entity.custom.BottleProjectile.BottleProjectileRenderer;
import net.actualaubrey.tf2buffmod.entity.custom.Engineer.EngineerRenderer;
import net.actualaubrey.tf2buffmod.entity.custom.Soldier.SoldierRenderer;
import net.actualaubrey.tf2buffmod.item.ModCreativeModTabs;
import net.actualaubrey.tf2buffmod.item.ModItems;
import net.actualaubrey.tf2buffmod.sounds.ModSounds;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(Tf2buffmod.MOD_ID)
public class Tf2buffmod {
    public static final String MOD_ID = "tf2buffmod";
    public static final Logger LOGGER = LogUtils.getLogger();

    public Tf2buffmod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModCreativeModTabs.register(modEventBus);

        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);

        ModSounds.register(modEventBus);
        ModEntities.register(modEventBus);

        modEventBus.addListener(this::commonSetup);

        ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT, Tf2BuffModClientConfigs.SPEC, "tf2buffmod-client.toml");
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Tf2BuffModCommonConfigs.SPEC, "tf2buffmod-common.toml");


        MinecraftForge.EVENT_BUS.register(this);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            SpawnPlacements.register(ModEntities.ENGINEER.get(),
                    SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                    Monster::checkMonsterSpawnRules);

            SpawnPlacements.register(ModEntities.SOLDIER.get(),
                    SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                    Monster::checkMonsterSpawnRules);

        });
    }
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }

    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {

            EntityRenderers.register(ModEntities.ENGINEER.get(), EngineerRenderer::new);
            EntityRenderers.register(ModEntities.SOLDIER.get(), SoldierRenderer::new);
            EntityRenderers.register(ModEntities.BOTTLE_PROJECTILE.get(), BottleProjectileRenderer::new);

        }
    }
}