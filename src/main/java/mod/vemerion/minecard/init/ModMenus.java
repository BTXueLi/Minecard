package mod.vemerion.minecard.init;

import mod.vemerion.minecard.Main;
import mod.vemerion.minecard.capability.DeckData;
import mod.vemerion.minecard.menu.DeckMenu;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.network.IContainerFactory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModMenus {
	public static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(BuiltInRegistries.MENU,
			Main.MODID);

	public static final DeferredHolder<MenuType<?>, MenuType<DeckMenu>> DECK = MENUS.register("deck",
			() -> IMenuTypeExtension.create((IContainerFactory<DeckMenu>) (id, inventory, data) -> new DeckMenu(id,
					inventory, data == null ? new DeckData(new ItemStack(ModItems.DECK.get()))
							: new DeckData(ItemStack.STREAM_CODEC.decode(data)))));
}
