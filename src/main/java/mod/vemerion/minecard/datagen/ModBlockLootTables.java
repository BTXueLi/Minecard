package mod.vemerion.minecard.datagen;

import java.util.Set;

import mod.vemerion.minecard.init.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;

public class ModBlockLootTables extends BlockLootSubProvider {

	public ModBlockLootTables(HolderLookup.Provider registries) {
		super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
	}

	@Override
	protected Iterable<Block> getKnownBlocks() {
		return () -> ModBlocks.BLOCKS.getEntries().stream().map(a -> (Block) a.get()).iterator();
	}

	@Override
	protected void generate() {
		dropSelf(ModBlocks.GAME.get());
	}
}
