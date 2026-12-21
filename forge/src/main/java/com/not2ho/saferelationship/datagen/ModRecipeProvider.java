package com.not2ho.saferelationship.datagen;

import com.not2ho.saferelationship.blocks.ModBlocks;
import com.not2ho.saferelationship.items.ModItems;
import com.not2ho.saferelationship.util.Colorizer;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.advancements.CriterionTrigger;
import net.minecraft.advancements.CriterionTriggerInstance;
import net.minecraft.advancements.critereon.BredAnimalsTrigger;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.common.Tags;
import net.minecraftforge.common.data.ForgeRecipeProvider;

import java.util.List;
import java.util.function.Consumer;

public class ModRecipeProvider extends RecipeProvider {


    public ModRecipeProvider(PackOutput output) {
        super(output);
    }

    List<Item> list = List.of(Items.BLACK_DYE, Items.BLUE_DYE, Items.BROWN_DYE, Items.CYAN_DYE, Items.GRAY_DYE, Items.GREEN_DYE, Items.LIGHT_BLUE_DYE, Items.LIGHT_GRAY_DYE, Items.LIME_DYE, Items.MAGENTA_DYE, Items.ORANGE_DYE, Items.PINK_DYE, Items.PURPLE_DYE, Items.RED_DYE, Items.YELLOW_DYE, Items.WHITE_DYE);

    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> consumer) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.CONDOM("white"), 1)
                .requires(ModItems.LATEX_BUCKET(), 1)
                .unlockedBy("has_latex_bucket", has(ModItems.LATEX_BUCKET()))
                .save(consumer, "innocent_condom");
        coloredcondomRecipe(consumer);
        coloredcondomblockRecipe(consumer);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.SCRATCHER(), 1).define('|', Items.STICK).define('*', Items.CACTUS)
                .pattern(" | ")
                .pattern(" | ")
                .pattern("*|*")
                .unlockedBy("has_stick", has(Items.STICK))
                .save(consumer);
    }
    void coloredcondomRecipe(Consumer<FinishedRecipe> consumer) {
        for(int i = 0; i < list.size(); i++) {
            String c = Colorizer.colors.get(i);
            var n = list.get(i);

            ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.CONDOM(c), 1)
                    .requires(n)
                    .requires(Ingredient.of(Colorizer.colors.stream().map(x -> new ItemStack(ModItems.CONDOM(x), 1))))
                    .unlockedBy("has_latex_bucket", has(ModItems.LATEX_BUCKET()))

                    .save(consumer, "condom_to_" + c);
        }
    }

    void coloredcondomblockRecipe(Consumer<FinishedRecipe> consumer) {
        Colorizer.colors.forEach(c ->
                nineBlockStorageRecipes(consumer, RecipeCategory.MISC, ModItems.CONDOM(c), RecipeCategory.BUILDING_BLOCKS, ModItems.COMPRESSED_CONDOM(c)));
    }
}
