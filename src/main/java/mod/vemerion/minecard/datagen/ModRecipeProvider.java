package mod.vemerion.minecard.datagen;

import java.util.concurrent.CompletableFuture;

import mod.vemerion.minecard.init.ModBlocks;
import mod.vemerion.minecard.init.ModItems;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.tags.ItemTags;
import net.neoforged.neoforge.common.Tags;

public class ModRecipeProvider extends RecipeProvider {

	public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
		super(output, registries);
	}

	@Override
	protected void buildRecipes(RecipeOutput output) {
		ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.GAME.get())
				.define('#', ItemTags.PLANKS).define('C', ModItems.CARD.get())
				.pattern("#C#").pattern(" # ").pattern("###")
				.unlockedBy("has_card", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.CARD.get()))
				.save(output);
		ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.DECK.get())
				.define('#', Tags.Items.LEATHERS).define('C', ModItems.CARD.get())
				.pattern("###").pattern("#C#").pattern("###")
				.unlockedBy("has_card", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.CARD.get()))
				.save(output);
	}
}
