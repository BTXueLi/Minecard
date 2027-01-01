package mod.vemerion.minecard.capability;

import java.util.Optional;

import mod.vemerion.minecard.init.ModItems;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.items.ComponentItemHandler;

/** The inventory of a deck item, backed by the vanilla container data component. */
public class DeckData extends ComponentItemHandler {

	public static final int CAPACITY = 3 * 9;

	public DeckData(ItemStack stack) {
		super(stack, DataComponents.CONTAINER, CAPACITY);
	}

	@Override
	public int getSlotLimit(int slot) {
		return 1;
	}

	@Override
	public boolean isItemValid(int slot, ItemStack stack) {
		return stack.isEmpty() || stack.is(ModItems.CARD.get());
	}

	public static Optional<DeckData> get(ItemStack stack) {
		return Optional.ofNullable(stack.getCapability(Capabilities.ItemHandler.ITEM))
				.filter(DeckData.class::isInstance).map(DeckData.class::cast);
	}
}
