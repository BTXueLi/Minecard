package mod.vemerion.minecard.init;

import mod.vemerion.minecard.Main;
import mod.vemerion.minecard.game.ability.CardCondition;
import mod.vemerion.minecard.game.ability.CardCondition.CardConditionType;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

public class ModCardConditions {
	private static final ResourceLocation REGISTRY_NAME = ResourceLocation.fromNamespaceAndPath(Main.MODID, "card_conditions");

	public static final DeferredRegister<CardConditionType<?>> CARD_CONDITIONS = DeferredRegister.create(REGISTRY_NAME,
			Main.MODID);

	private static final Registry<CardConditionType<?>> REGISTRY = CARD_CONDITIONS.makeRegistry(builder -> {});

	public static Registry<CardConditionType<?>> getRegistry() {
		return REGISTRY;
	}

	public static final DeferredHolder<CardConditionType<?>, CardConditionType<? extends CardCondition>> NO_CONDITION = CARD_CONDITIONS
			.register("no_condition",
					() -> new CardConditionType<CardCondition.NoCondition>(CardCondition.NoCondition.CODEC));
	public static final DeferredHolder<CardConditionType<?>, CardConditionType<? extends CardCondition>> AND = CARD_CONDITIONS.register("and",
			() -> new CardConditionType<CardCondition.And>(CardCondition.And.CODEC));
	public static final DeferredHolder<CardConditionType<?>, CardConditionType<? extends CardCondition>> OR = CARD_CONDITIONS.register("or",
			() -> new CardConditionType<CardCondition.Or>(CardCondition.Or.CODEC));
	public static final DeferredHolder<CardConditionType<?>, CardConditionType<? extends CardCondition>> NOT = CARD_CONDITIONS.register("not",
			() -> new CardConditionType<CardCondition.Not>(CardCondition.Not.CODEC));
	public static final DeferredHolder<CardConditionType<?>, CardConditionType<? extends CardCondition>> ENTITY = CARD_CONDITIONS
			.register("entity", () -> new CardConditionType<CardCondition.Entity>(CardCondition.Entity.CODEC));
	public static final DeferredHolder<CardConditionType<?>, CardConditionType<? extends CardCondition>> OPERATOR = CARD_CONDITIONS.register(
			"operator",
			() -> new CardConditionType<CardCondition.OperatorCondition>(CardCondition.OperatorCondition.CODEC));

}
