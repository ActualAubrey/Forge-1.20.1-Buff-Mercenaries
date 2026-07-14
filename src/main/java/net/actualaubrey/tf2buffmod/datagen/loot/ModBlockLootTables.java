package net.actualaubrey.tf2buffmod.datagen.loot;

import net.actualaubrey.tf2buffmod.block.ModBlocks;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.RegistryObject;

import java.util.Set;

public class ModBlockLootTables extends BlockLootSubProvider {
    public ModBlockLootTables() {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags());
    }

    //.dropself makes blocks drop themselves if mined. .add for ores or if you want a block to drop something else.
    @Override
    protected void generate() {
        this.dropSelf(ModBlocks.SOLDIER_BLOCK.get());
        this.dropSelf(ModBlocks.ENGINEER_BLOCK.get());
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(RegistryObject::get)::iterator;
    }
}
