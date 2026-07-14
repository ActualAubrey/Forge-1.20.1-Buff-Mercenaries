package net.actualaubrey.tf2buffmod.datagen;

import net.actualaubrey.tf2buffmod.block.ModBlocks;
import net.actualaubrey.tf2buffmod.item.ModItems;
import net.actualaubrey.tf2buffmod.util.ModTags;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.crafting.conditions.IConditionBuilder;

import java.util.function.Consumer;

public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder {

    public ModRecipeProvider(PackOutput pOutput) {
        super(pOutput);
    }

    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> pWriter) {
        nineByNineBlockRecipe(
                pWriter,
                ModBlocks.SOLDIER_BLOCK.get(),
                ModItems.SOLDIER_ITEM.get()
        );

        nineByNineBlockRecipe(
                pWriter,
                ModBlocks.ENGINEER_BLOCK.get(),
                ModItems.ENGINEER_ITEM.get()
        );
        uncraftBlockRecipe(
                pWriter,
                ModBlocks.SOLDIER_BLOCK.get(),
                ModItems.SOLDIER_ITEM.get()
        );

        uncraftBlockRecipe(
                pWriter,
                ModBlocks.ENGINEER_BLOCK.get(),
                ModItems.ENGINEER_ITEM.get()
        );
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.TICK_TOCK_MUSIC_DISC.get())
                .pattern("TTT")
                .pattern("TDT")
                .pattern("TTT")
                .define('T', ModTags.Items.MERC_ITEMS)
                .define('D', ItemTags.MUSIC_DISCS)
                .unlockedBy("has_merc_items", has(ModTags.Items.MERC_ITEMS))
                .save(pWriter);

    }
    private void nineByNineBlockRecipe(Consumer<FinishedRecipe> writer, Block block, Item item) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, block)
                .pattern("AAA")
                .pattern("AAA")
                .pattern("AAA")
                .define('A', item)
                .unlockedBy(getHasName(item), has(item))
                .save(writer);
    }
        private void uncraftBlockRecipe(Consumer<FinishedRecipe> writer, Block block, Item item) {
            ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, item, 9)
                    .requires(block)
                    .unlockedBy(getHasName(block), has(block))
                    .save(writer);
        }
 }
