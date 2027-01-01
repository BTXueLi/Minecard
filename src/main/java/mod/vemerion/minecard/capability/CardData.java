package mod.vemerion.minecard.capability;

import java.util.Optional;

import mod.vemerion.minecard.Main;
import mod.vemerion.minecard.game.Cards;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/** Stores the card type on an {@link ItemStack} using a data component. */
public class CardData {

	public static final DeferredRegister.DataComponents DATA_COMPONENTS = DeferredRegister
			.createDataComponents(Registries.DATA_COMPONENT_TYPE, Main.MODID);

	public static final DeferredHolder<DataComponentType<?>, DataComponentType<ResourceLocation>> CARD_TYPE = DATA_COMPONENTS
			.registerComponentType("card_type",
					builder -> builder.persistent(ResourceLocation.CODEC)
							.networkSynchronized(ResourceLocation.STREAM_CODEC));

	private final ItemStack owner;

	public CardData(ItemStack owner) {
		this.owner = owner;
	}

	public void setType(ResourceLocation type) {
		owner.set(CARD_TYPE, type);
	}

	public void setType(EntityType<?> type) {
		setType(BuiltInRegistries.ENTITY_TYPE.getKey(type));
	}

	public ResourceLocation getType() {
		return owner.getOrDefault(CARD_TYPE, Cards.EMPTY);
	}

	public static Optional<CardData> get(ItemStack stack) {
		return stack.isEmpty() ? Optional.empty() : Optional.of(new CardData(stack));
	}

	public static Optional<ResourceLocation> getType(ItemStack stack) {
		return Optional.ofNullable(stack.get(CARD_TYPE.get()));
	}
}
