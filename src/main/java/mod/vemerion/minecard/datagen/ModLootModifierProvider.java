package mod.vemerion.minecard.datagen;

import java.util.concurrent.CompletableFuture;

import mod.vemerion.minecard.Main;
import mod.vemerion.minecard.game.Cards;
import mod.vemerion.minecard.init.ModLootModifiers;
import mod.vemerion.minecard.lootmodifier.CardLootModifier;
import mod.vemerion.minecard.lootmodifier.CardTreasureLootModifier;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.random.SimpleWeightedRandomList;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.predicates.AnyOfCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemKilledByPlayerCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.neoforged.neoforge.common.data.GlobalLootModifierProvider;
import net.neoforged.neoforge.common.loot.LootTableIdCondition;

public class ModLootModifierProvider extends GlobalLootModifierProvider {

	public ModLootModifierProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
		super(output, registries, Main.MODID);
	}

	@Override
	protected void start() {
		add("card", new CardLootModifier(
				new LootItemCondition[] { LootItemKilledByPlayerCondition.killedByPlayer().build() }));

		var builder = SimpleWeightedRandomList.<ResourceLocation>builder();
		for (var spell : Cards.SPELLS) {
			builder.add(spell, 1);
		}
		add("card_treasure", new CardTreasureLootModifier(
				new LootItemCondition[] { LootItemRandomChanceCondition.randomChance(0.2f).build(),
						tables(BuiltInLootTables.ABANDONED_MINESHAFT, BuiltInLootTables.BASTION_TREASURE,
								BuiltInLootTables.BURIED_TREASURE, BuiltInLootTables.DESERT_PYRAMID,
								BuiltInLootTables.END_CITY_TREASURE, BuiltInLootTables.JUNGLE_TEMPLE,
								BuiltInLootTables.NETHER_BRIDGE, BuiltInLootTables.SIMPLE_DUNGEON,
								BuiltInLootTables.STRONGHOLD_CORRIDOR, BuiltInLootTables.WOODLAND_MANSION) },
				builder.build()));
	}

	private LootItemCondition tables(ResourceKey<LootTable>... tables) {
		var builder = new AnyOfCondition.Builder();
		for (var table : tables) {
			builder.or(LootTableIdCondition.builder(table.location()));
		}
		return builder.build();
	}
}
