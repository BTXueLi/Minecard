package mod.vemerion.minecard.datagen;

import java.util.List;
import java.util.function.Consumer;

import mod.vemerion.minecard.Main;
import mod.vemerion.minecard.advancement.ModCollectCardTrigger;
import mod.vemerion.minecard.advancement.ModFinishGameTrigger;
import mod.vemerion.minecard.advancement.ModGameTrigger;
import mod.vemerion.minecard.game.Cards;
import mod.vemerion.minecard.init.ModItems;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementRequirements;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.raid.Raid;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.data.AdvancementProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModAdvancementProvider implements AdvancementProvider.AdvancementGenerator {

	private static final List<EntityType<?>> BOSSES = List.of(EntityType.ENDER_DRAGON, EntityType.WITHER);
	private static final List<EntityType<?>> MOBS = List.of(EntityType.SNOW_GOLEM, EntityType.WITHER_SKELETON,
			EntityType.VILLAGER, EntityType.PHANTOM, EntityType.ELDER_GUARDIAN, EntityType.SHULKER,
			EntityType.ENDERMITE, EntityType.DONKEY, EntityType.WOLF, EntityType.STRAY, EntityType.LLAMA,
			EntityType.STRIDER, EntityType.CAVE_SPIDER, EntityType.WITCH, EntityType.PILLAGER, EntityType.PIGLIN_BRUTE,
			EntityType.ZOMBIE, EntityType.CAT, EntityType.VINDICATOR, EntityType.MULE, EntityType.SHEEP,
			EntityType.CREEPER, EntityType.SPIDER, EntityType.SKELETON_HORSE, EntityType.PIG, EntityType.TRADER_LLAMA,
			EntityType.GOAT, EntityType.FOX, EntityType.HORSE, EntityType.ENDERMAN, EntityType.BLAZE, EntityType.SALMON,
			EntityType.MAGMA_CUBE, EntityType.GLOW_SQUID, EntityType.ZOGLIN, EntityType.BEE, EntityType.CHICKEN,
			EntityType.AXOLOTL, EntityType.MOOSHROOM, EntityType.DROWNED, EntityType.IRON_GOLEM, EntityType.SQUID,
			EntityType.COW, EntityType.DOLPHIN, EntityType.ZOMBIE_VILLAGER, EntityType.PIGLIN, EntityType.VEX,
			EntityType.HOGLIN, EntityType.SLIME, EntityType.RABBIT, EntityType.PUFFERFISH, EntityType.OCELOT,
			EntityType.GHAST, EntityType.TURTLE, EntityType.WANDERING_TRADER, EntityType.POLAR_BEAR, EntityType.RAVAGER,
			EntityType.HUSK, EntityType.GUARDIAN, EntityType.SKELETON, EntityType.SILVERFISH, EntityType.EVOKER,
			EntityType.TROPICAL_FISH, EntityType.PARROT, EntityType.COD, EntityType.BAT, EntityType.PANDA,
			EntityType.ZOMBIFIED_PIGLIN);

	@Override
	public void generate(HolderLookup.Provider registries, Consumer<AdvancementHolder> saver,
			ExistingFileHelper fileHelper) {
		var root = Advancement.Builder.advancement()
				.display(ModItems.EMPTY_CARD_FULL.get(), title("root"), description("root"),
						ResourceLocation.fromNamespaceAndPath(Main.MODID, "textures/block/game_top.png"),
						AdvancementType.TASK, true, true, false)
				.addCriterion("has_card", InventoryChangeTrigger.TriggerInstance.hasItems(ModItems.CARD.get()))
				.save(saver, path("root"), fileHelper);
		Advancement.Builder.advancement().parent(root)
				.display(ModItems.GAME.get(), title("win"), description("win"), null, AdvancementType.TASK, true, true,
						false)
				.addCriterion("won_game", ModFinishGameTrigger.Instance.create(ModFinishGameTrigger.Type.WIN_GAME))
				.save(saver, path("win"), fileHelper);
		Advancement.Builder.advancement().parent(root)
				.display(Items.BOOK, title("tutorial"), description("tutorial"), null, AdvancementType.TASK, true,
						true, false)
				.addCriterion("tutorial",
						ModFinishGameTrigger.Instance.create(ModFinishGameTrigger.Type.COMPLETE_TUTORIAL))
				.save(saver, path("tutorial"), fileHelper);
		Advancement.Builder.advancement().parent(root)
				.display(Items.REDSTONE, title("win_ai"), description("win_ai"), null, AdvancementType.TASK, true,
						true, false)
				.addCriterion("won_agains_ai", ModFinishGameTrigger.Instance.create(ModFinishGameTrigger.Type.WIN_AI))
				.save(saver, path("win_ai"), fileHelper);

		Advancement.Builder.advancement().parent(root)
				.display(Items.ZOMBIE_HEAD, title("zombie_buff"), description("zombie_buff"), null,
						AdvancementType.GOAL, true, true, false)
				.addCriterion("zombie_buff",
						ModGameTrigger.Instance.create(ResourceLocation.fromNamespaceAndPath(Main.MODID, "zombie_buff")))
				.save(saver, path("zombie_buff"), fileHelper);
		Advancement.Builder.advancement().parent(root)
				.display(Items.WITHER_SKELETON_SKULL, title("discount_wither"), description("discount_wither"), null,
						AdvancementType.GOAL, true, true, false)
				.addCriterion("discount_wither", ModGameTrigger.Instance
						.create(ResourceLocation.fromNamespaceAndPath(Main.MODID, "discount_wither")))
				.save(saver, path("discount_wither"), fileHelper);
		Advancement.Builder.advancement().parent(root)
				.display(Raid.getLeaderBannerInstance(registries.lookupOrThrow(Registries.BANNER_PATTERN)),
						title("sweeping_edge"), description("sweeping_edge"), null, AdvancementType.GOAL, true, true,
						false)
				.addCriterion("sweeping_edge", ModGameTrigger.Instance
						.create(ResourceLocation.fromNamespaceAndPath(Main.MODID, "sweeping_edge")))
				.save(saver, path("sweeping_edge"), fileHelper);
		Advancement.Builder.advancement().parent(root)
				.display(Items.IRON_INGOT, title("iron_golem_farm"), description("iron_golem_farm"), null,
						AdvancementType.GOAL, true, true, false)
				.addCriterion("iron_golem_farm", ModGameTrigger.Instance
						.create(ResourceLocation.fromNamespaceAndPath(Main.MODID, "iron_golem_farm")))
				.save(saver, path("iron_golem_farm"), fileHelper);

		collect(Advancement.Builder.advancement(), BOSSES.stream().map(e -> BuiltInRegistries.ENTITY_TYPE.getKey(e)).toList())
				.parent(root).display(Items.DRAGON_HEAD, title("collect_boss"), description("collect_boss"), null,
						AdvancementType.GOAL, true, true, false)
				.requirements(AdvancementRequirements.Strategy.OR).save(saver, path("collect_boss"), fileHelper);
		collect(Advancement.Builder.advancement(), Cards.SPELLS).parent(root).display(Items.CHEST,
				title("collect_spells"), description("collect_spells"), null, AdvancementType.CHALLENGE, true, true,
				false).save(saver, path("collect_spells"), fileHelper);
		collect(Advancement.Builder.advancement(), MOBS.stream().map(e -> BuiltInRegistries.ENTITY_TYPE.getKey(e)).toList())
				.parent(root)
				.display(Items.EGG, title("collect_mobs"), description("collect_mobs"), null,
						AdvancementType.CHALLENGE, true, true, false)
				.save(saver, path("collect_mobs"), fileHelper);
	}

	private Advancement.Builder collect(Advancement.Builder builder, Iterable<ResourceLocation> cards) {
		for (var c : cards) {
			builder.addCriterion("has_" + c.toString(), ModCollectCardTrigger.Instance.create(c));
		}
		return builder;
	}

	private Component title(String s) {
		return Component.translatable(titleKey(s));
	}

	private Component description(String s) {
		return Component.translatable(descriptionKey(s));
	}

	public static String titleKey(String s) {
		return "advancements." + Main.MODID + "." + s + ".title";
	}

	public static String descriptionKey(String s) {
		return "advancements." + Main.MODID + "." + s + ".description";
	}

	private ResourceLocation path(String s) {
		return ResourceLocation.fromNamespaceAndPath(Main.MODID, s);
	}
}
