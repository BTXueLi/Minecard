package mod.vemerion.minecard.init;

import mod.vemerion.minecard.Main;
import mod.vemerion.minecard.game.ability.CardSelectionMethod;
import mod.vemerion.minecard.game.ability.CardSelectionMethod.CardSelectionMethodType;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

public class ModCardSelectionMethods {
	private static final ResourceLocation REGISTRY_NAME = ResourceLocation.fromNamespaceAndPath(Main.MODID, "card_selection_methods");

	public static final DeferredRegister<CardSelectionMethodType<?>> CARD_SELECTION_METHODS = DeferredRegister
			.create(REGISTRY_NAME, Main.MODID);

	private static final Registry<CardSelectionMethodType<?>> REGISTRY = CARD_SELECTION_METHODS.makeRegistry(builder -> {});

	public static Registry<CardSelectionMethodType<?>> getRegistry() {
		return REGISTRY;
	}

	public static final DeferredHolder<CardSelectionMethodType<?>, CardSelectionMethodType<? extends CardSelectionMethod>> ALL = CARD_SELECTION_METHODS
			.register("all", () -> new CardSelectionMethodType<CardSelectionMethod.All>(CardSelectionMethod.All.CODEC));
	public static final DeferredHolder<CardSelectionMethodType<?>, CardSelectionMethodType<? extends CardSelectionMethod>> RANDOM = CARD_SELECTION_METHODS
			.register("random",
					() -> new CardSelectionMethodType<CardSelectionMethod.Random>(CardSelectionMethod.Random.CODEC));
	public static final DeferredHolder<CardSelectionMethodType<?>, CardSelectionMethodType<? extends CardSelectionMethod>> CHOICE = CARD_SELECTION_METHODS
			.register("choice",
					() -> new CardSelectionMethodType<CardSelectionMethod.Choice>(CardSelectionMethod.Choice.CODEC));

}
