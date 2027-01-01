package mod.vemerion.minecard.init;

import mod.vemerion.minecard.Main;
import mod.vemerion.minecard.game.ability.CardOperator;
import mod.vemerion.minecard.game.ability.CardOperator.CardOperatorType;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

public class ModCardOperators {
	private static final ResourceLocation REGISTRY_NAME = ResourceLocation.fromNamespaceAndPath(Main.MODID, "card_operators");

	public static final DeferredRegister<CardOperatorType<?>> CARD_OPERATORS = DeferredRegister.create(REGISTRY_NAME,
			Main.MODID);

	private static final Registry<CardOperatorType<?>> REGISTRY = CARD_OPERATORS.makeRegistry(builder -> {});

	public static Registry<CardOperatorType<?>> getRegistry() {
		return REGISTRY;
	}

	public static final DeferredHolder<CardOperatorType<?>, CardOperatorType<? extends CardOperator>> VARIABLE = CARD_OPERATORS
			.register("variable", () -> new CardOperatorType<CardOperator.Variable>(CardOperator.Variable.CODEC));
	public static final DeferredHolder<CardOperatorType<?>, CardOperatorType<? extends CardOperator>> CONSTANT = CARD_OPERATORS
			.register("constant", () -> new CardOperatorType<CardOperator.Constant>(CardOperator.Constant.CODEC));
	public static final DeferredHolder<CardOperatorType<?>, CardOperatorType<? extends CardOperator>> RANDOM = CARD_OPERATORS.register(
			"random", () -> new CardOperatorType<CardOperator.RandomOperator>(CardOperator.RandomOperator.CODEC));
	public static final DeferredHolder<CardOperatorType<?>, CardOperatorType<? extends CardOperator>> ADD = CARD_OPERATORS.register("add",
			() -> new CardOperatorType<CardOperator.Add>(CardOperator.Add.CODEC));
	public static final DeferredHolder<CardOperatorType<?>, CardOperatorType<? extends CardOperator>> SUB = CARD_OPERATORS.register("sub",
			() -> new CardOperatorType<CardOperator.Sub>(CardOperator.Sub.CODEC));
	public static final DeferredHolder<CardOperatorType<?>, CardOperatorType<? extends CardOperator>> MUL = CARD_OPERATORS.register("mul",
			() -> new CardOperatorType<CardOperator.Mul>(CardOperator.Mul.CODEC));
	public static final DeferredHolder<CardOperatorType<?>, CardOperatorType<? extends CardOperator>> GREATER_THAN = CARD_OPERATORS.register(
			"greater_than", () -> new CardOperatorType<CardOperator.GreaterThan>(CardOperator.GreaterThan.CODEC));
	public static final DeferredHolder<CardOperatorType<?>, CardOperatorType<? extends CardOperator>> NEGATE = CARD_OPERATORS
			.register("negate", () -> new CardOperatorType<CardOperator.Negate>(CardOperator.Negate.CODEC));
	public static final DeferredHolder<CardOperatorType<?>, CardOperatorType<? extends CardOperator>> COLLECTED_COUNT = CARD_OPERATORS
			.register("collected_count",
					() -> new CardOperatorType<CardOperator.CollectedCount>(CardOperator.CollectedCount.CODEC));
	public static final DeferredHolder<CardOperatorType<?>, CardOperatorType<? extends CardOperator>> COLLECTED_ANY = CARD_OPERATORS
			.register("collected_any",
					() -> new CardOperatorType<CardOperator.CollectedAny>(CardOperator.CollectedAny.CODEC));

}
