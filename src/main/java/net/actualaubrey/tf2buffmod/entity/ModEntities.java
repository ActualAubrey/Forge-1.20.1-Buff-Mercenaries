package net.actualaubrey.tf2buffmod.entity;

import net.actualaubrey.tf2buffmod.Tf2buffmod;
import net.actualaubrey.tf2buffmod.entity.custom.BottleProjectile.BottleProjectileEntity;
import net.actualaubrey.tf2buffmod.entity.custom.Engineer.EngineerEntity;
import net.actualaubrey.tf2buffmod.entity.custom.Soldier.SoldierEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, Tf2buffmod.MOD_ID);

    public static final RegistryObject<EntityType<EngineerEntity>> ENGINEER =
            ENTITY_TYPES.register("engineer", () -> EntityType.Builder.of(EngineerEntity::new, MobCategory.MONSTER)
                    .sized(2.5f, 2.5f).build("engineer"));

    public static final RegistryObject<EntityType<SoldierEntity>> SOLDIER =
            ENTITY_TYPES.register("soldier", () -> EntityType.Builder.of(SoldierEntity::new, MobCategory.MONSTER)
                    .sized(2.5f, 2.5f).build("soldier"));

    public static final RegistryObject<EntityType<BottleProjectileEntity>> BOTTLE_PROJECTILE =
            ENTITY_TYPES.register("bottle_projectile", () ->
                    EntityType.Builder.<BottleProjectileEntity>of(BottleProjectileEntity::new, MobCategory.MISC)
                            .sized(0.3F, 0.3F)
                            .clientTrackingRange(8)
                            .updateInterval(1)
                            .build("bottle_projectile"));



    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}
