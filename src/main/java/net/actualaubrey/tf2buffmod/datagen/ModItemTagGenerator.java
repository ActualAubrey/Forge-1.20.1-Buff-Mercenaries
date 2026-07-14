package net.actualaubrey.tf2buffmod.datagen;

import net.actualaubrey.tf2buffmod.Tf2buffmod;
import net.actualaubrey.tf2buffmod.item.ModItems;
import net.actualaubrey.tf2buffmod.util.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModItemTagGenerator extends ItemTagsProvider {
    public ModItemTagGenerator(PackOutput p_275343_, CompletableFuture<HolderLookup.Provider> p_275729_,
                               CompletableFuture<TagLookup<Block>> p_275322_, @Nullable ExistingFileHelper existingFileHelper) {
        super(p_275343_, p_275729_, p_275322_, Tf2buffmod.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider pProvider) {

        this.tag(ItemTags.MUSIC_DISCS)
                .add(ModItems.TICK_TOCK_MUSIC_DISC.get());

        this.tag(ModTags.Items.MERC_ITEMS)
                .add(ModItems.SOLDIER_ITEM.get(), ModItems.ENGINEER_ITEM.get());
    }
}
