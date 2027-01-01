package mod.vemerion.minecard.item;

import mod.vemerion.minecard.capability.DeckData;
import mod.vemerion.minecard.menu.DeckMenu;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class DeckItem extends Item {

	public DeckItem() {
		super(new Item.Properties().stacksTo(1));
	}

	@Override
	public InteractionResultHolder<ItemStack> use(Level level, Player playerIn, InteractionHand handIn) {
		var stack = playerIn.getItemInHand(handIn);
		if (!level.isClientSide) {
			DeckData.get(stack).ifPresent(data -> {
				playerIn.openMenu(new SimpleMenuProvider(
						(id, inventory, player) -> new DeckMenu(id, inventory, data), getName(stack)),
						buffer -> ItemStack.STREAM_CODEC.encode(buffer, stack));
			});
		}

		return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
	}

}
