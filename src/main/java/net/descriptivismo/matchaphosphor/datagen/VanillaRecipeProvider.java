package net.descriptivismo.matchaphosphor.datagen;

import net.descriptivismo.matchaphosphor.MatchaPhosphor;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.registries.MultiRegistryBootstrap;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.Tags;

public class VanillaRecipeProvider extends RecipeProvider {

    protected VanillaRecipeProvider(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
        super(recipeOutput, advancementOutput);
    }

    public static MultiRegistryBootstrap create() {
        return RecipeProvider.asBootstrap(VanillaRecipeProvider::new);
    }

    @Override
    protected void buildRecipes() {

        shaped(
                RecipeCategory.BUILDING_BLOCKS,
                Items.END_ROD, 6
        )
                .define('S', Tags.BlockItems.GLASS_PANES_COLORLESS.item())
                .define('E', Items.GLOW_INK_SAC)
                .pattern("SES")
                .pattern("SES")
                .pattern("SES")
                .unlockedBy("has_phosphor", has(Items.GLOW_INK_SAC))
                .save(output);

    }

}
