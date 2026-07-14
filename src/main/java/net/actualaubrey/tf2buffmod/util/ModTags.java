package net.actualaubrey.tf2buffmod.util;

import net.actualaubrey.tf2buffmod.Tf2buffmod;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static class Blocks {

        private static TagKey<Block> tag(String name) {
            return BlockTags.create(new ResourceLocation(Tf2buffmod.MOD_ID, name));
        }
    }

    public static class Items {
        public static final TagKey<Item> MERC_ITEMS = tag("merc_items");

        private static TagKey<Item> tag(String name) {
            return ItemTags.create(new ResourceLocation(Tf2buffmod.MOD_ID, name));

        }
    }
}