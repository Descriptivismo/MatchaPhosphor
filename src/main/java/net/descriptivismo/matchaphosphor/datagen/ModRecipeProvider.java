package net.descriptivismo.matchaphosphor.datagen;

import net.descriptivismo.matchaphosphor.MatchaPhosphor;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.Tags;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider {

    public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput output) {

        froglightRecipe(output, Items.PEARLESCENT_FROGLIGHT, Tags.Items.DYES_MAGENTA, "pearlescent_froglight");
        froglightRecipe(output, Items.OCHRE_FROGLIGHT, Tags.Items.DYES_YELLOW, "ochre_froglight");
        froglightRecipe(output, Items.VERDANT_FROGLIGHT, Tags.Items.DYES_LIME, "verdant_froglight");

        ShapedRecipeBuilder.shaped(
                        RecipeCategory.BUILDING_BLOCKS,
                        Items.END_ROD, 6
        )
                .define('S', Tags.Items.GLASS_PANES_COLORLESS)
                .define('E', Items.GLOW_INK_SAC)
                .pattern("SES")
                .pattern("SES")
                .pattern("SES")
                .unlockedBy("has_phosphor", has(Items.GLOW_INK_SAC))
                .save(output);

        SimpleCookingRecipeBuilder.smelting(
                        Ingredient.of(Items.GLOW_LICHEN),
                        RecipeCategory.MISC,
                        Items.GLOW_INK_SAC,
                        0.3F, 200
        )
                .unlockedBy("has_glow_lichen", has(Items.GLOW_LICHEN))
                .save(output, resourceLocation("phosphor_from_glow_lichen"));

    }

    private void froglightRecipe(RecipeOutput recipeOutput, ItemLike froglight, TagKey<Item> dye, String froglightName) {
        ShapedRecipeBuilder.shaped(
                        RecipeCategory.BUILDING_BLOCKS,
                        froglight, 4
                )
                .define('R', Tags.Items.GLASS_BLOCKS_COLORLESS)
                .define('G', Items.GLOW_INK_SAC)
                .define('P', dye)
                .pattern("GRG")
                .pattern("RPR")
                .pattern("GRG")
                .unlockedBy("has_phosphor", has(Items.GLOW_INK_SAC))
                .save(recipeOutput, resourceLocation(froglightName));
    }

    private ResourceLocation resourceLocation(String name) {
        return ResourceLocation.fromNamespaceAndPath(MatchaPhosphor.MODID, name);
    }
}
