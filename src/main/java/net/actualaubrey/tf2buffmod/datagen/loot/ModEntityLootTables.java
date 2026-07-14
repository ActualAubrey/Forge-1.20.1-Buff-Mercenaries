package net.actualaubrey.tf2buffmod.datagen.loot;

import net.actualaubrey.tf2buffmod.entity.ModEntities;
import net.actualaubrey.tf2buffmod.item.ModItems;
import net.minecraft.data.loot.EntityLootSubProvider;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraftforge.registries.RegistryObject;

public class ModEntityLootTables extends EntityLootSubProvider {

    public ModEntityLootTables() {
        super(FeatureFlags.REGISTRY.allFlags());
    }

    @Override
    public void generate() {
        this.add(ModEntities.ENGINEER.get(),
                LootTable.lootTable().withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(9))
                        .add(LootItem.lootTableItem(ModItems.ENGINEER_ITEM.get()))));
       this.add(ModEntities.SOLDIER.get(), LootTable.lootTable().withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(9))
                .add(LootItem.lootTableItem(ModItems.SOLDIER_ITEM.get()))));
    }

    @Override
    protected java.util.stream.Stream<EntityType<?>> getKnownEntityTypes() {
        return ModEntities.ENTITY_TYPES.getEntries()
                .stream()
                .map(RegistryObject::get);
    }
    }