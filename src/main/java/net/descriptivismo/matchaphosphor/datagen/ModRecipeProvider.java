package net.descriptivismo.matchaphosphor.datagen;

import net.descriptivismo.matchaphosphor.MatchaPhosphor;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.MultiRegistryBootstrap;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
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

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider {

    protected ModRecipeProvider(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
        super(recipeOutput, advancementOutput);
    }

    public static MultiRegistryBootstrap create() {
        return RecipeProvider.asBootstrap(ModRecipeProvider::new);
    }

    @Override
    protected void buildRecipes() {

        froglightRecipe(output, Items.PEARLESCENT_FROGLIGHT, Tags.Items.DYES_MAGENTA, "pearlescent_froglight");
        froglightRecipe(output, Items.OCHRE_FROGLIGHT, Tags.Items.DYES_YELLOW, "ochre_froglight");
        froglightRecipe(output, Items.VERDANT_FROGLIGHT, Tags.Items.DYES_LIME, "verdant_froglight");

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
                .save(output, "minecraft:bruh");

        SimpleCookingRecipeBuilder.smelting(
                        Ingredient.of(Items.GLOW_LICHEN),
                        RecipeCategory.MISC,
                        CookingBookCategory.MISC,
                        Items.GLOW_INK_SAC,
                        0.3F, 200
        )
                .unlockedBy("has_glow_lichen", has(Items.GLOW_LICHEN))
                .save(output, recipeKey("phosphor_from_glow_lichen"));

    }

    private void froglightRecipe(RecipeOutput recipeOutput, ItemLike froglight, TagKey<Item> dye, String froglightName) {
        shaped(
                        RecipeCategory.BUILDING_BLOCKS,
                        froglight, 4
                )
                .define('R', Tags.BlockItems.GLASS_BLOCKS_COLORLESS.item())
                .define('G', Items.GLOW_INK_SAC)
                .define('P', dye)
                .pattern("GRG")
                .pattern("RPR")
                .pattern("GRG")
                .unlockedBy("has_phosphor", has(Items.GLOW_INK_SAC))
                .save(recipeOutput, recipeKey(froglightName));
    }

    private ResourceKey<Recipe<?>> recipeKey(String name) {
        return ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(MatchaPhosphor.MODID, name));
    }
}
