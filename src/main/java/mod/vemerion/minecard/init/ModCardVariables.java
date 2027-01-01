package mod.vemerion.minecard.init;

import com.mojang.serialization.Codec;

import mod.vemerion.minecard.Main;
import mod.vemerion.minecard.game.ability.CardVariable;
import mod.vemerion.minecard.game.ability.CardVariable.CardVariableType;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

public class ModCardVariables {
	private static final ResourceLocation REGISTRY_NAME = ResourceLocation.fromNamespaceAndPath(Main.MODID, "card_variables");

	public static final DeferredRegister<CardVariableType<?>> CARD_VARIABLES = DeferredRegister.create(REGISTRY_NAME,
			Main.MODID);

	private static final Registry<CardVariableType<?>> REGISTRY = CARD_VARIABLES.makeRegistry(builder -> {});

	public static Registry<CardVariableType<?>> getRegistry() {
		return REGISTRY;
	}

	public static final DeferredHolder<CardVariableType<?>, CardVariableType<? extends CardVariable>> COST = CARD_VARIABLES.register("cost",
			() -> new CardVariableType<CardVariable.SimpleVariable>(Codec.unit(CardVariable.COST)));
	public static final DeferredHolder<CardVariableType<?>, CardVariableType<? extends CardVariable>> DAMAGE = CARD_VARIABLES.register(
			"damage", () -> new CardVariableType<CardVariable.SimpleVariable>(Codec.unit(CardVariable.DAMAGE)));
	public static final DeferredHolder<CardVariableType<?>, CardVariableType<? extends CardVariable>> MAX_HEALTH = CARD_VARIABLES.register(
			"max_health", () -> new CardVariableType<CardVariable.SimpleVariable>(Codec.unit(CardVariable.MAX_HEALTH)));
	public static final DeferredHolder<CardVariableType<?>, CardVariableType<? extends CardVariable>> HEALTH = CARD_VARIABLES.register(
			"health", () -> new CardVariableType<CardVariable.SimpleVariable>(Codec.unit(CardVariable.HEALTH)));
	public static final DeferredHolder<CardVariableType<?>, CardVariableType<? extends CardVariable>> PROPERTY = CARD_VARIABLES.register(
			"property", () -> new CardVariableType<CardVariable.PropertyVariable>(CardVariable.PropertyVariable.CODEC));

}
