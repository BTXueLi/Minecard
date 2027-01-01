package mod.vemerion.minecard.init;

import javax.annotation.Nullable;

import mod.vemerion.minecard.Main;
import mod.vemerion.minecard.capability.CardData;
import mod.vemerion.minecard.game.Cards;
import mod.vemerion.minecard.item.CardItem;
import mod.vemerion.minecard.item.DeckItem;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
	public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(BuiltInRegistries.ITEM, Main.MODID);
	public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister
			.create(Registries.CREATIVE_MODE_TAB, Main.MODID);

	public static final DeferredHolder<Item, Item> EMPTY_CARD_FRONT = ITEMS.register("empty_card_front", () -> new Item(new Item.Properties()));
	public static final DeferredHolder<Item, Item> EMPTY_CARD_BACK = ITEMS.register("empty_card_back", () -> new Item(new Item.Properties()));
	public static final DeferredHolder<Item, Item> EMPTY_CARD_FULL = ITEMS
			.register("empty_card_full", () -> new Item(new Item.Properties()));
	public static final DeferredHolder<Item, CardItem> CARD = ITEMS.register("card", () -> new CardItem());
	public static final DeferredHolder<Item, DeckItem> DECK = ITEMS.register("deck", () -> new DeckItem());
	public static final DeferredHolder<Item, Item> GAME = ITEMS.register("game",
			() -> new BlockItem(ModBlocks.GAME.get(), new Item.Properties()) {
				@Override
				public int getBurnTime(ItemStack itemStack, @Nullable RecipeType<?> recipeType) {
					return 300;
				}
			});

	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MOD_CREATIVE_MODE_TAB = CREATIVE_MODE_TABS
			.register(Main.MODID, () -> CreativeModeTab.builder()
					.title(Component.translatable("itemGroup." + Main.MODID))
					.icon(() -> DECK.get().getDefaultInstance())
					.displayItems((parameters, output) -> {
						output.accept(DECK.get());
						output.accept(GAME.get());
						addCardVariants(output);
					}).build());

	private static void addCardVariants(CreativeModeTab.Output output) {
		for (var type : BuiltInRegistries.ENTITY_TYPE) {
			if (!Cards.isAllowed(type))
				continue;
			var stack = new ItemStack(CARD.get());
			CardData.get(stack).ifPresent(data -> data.setType(type));
			output.accept(stack);
		}
		for (var spell : Cards.SPELLS) {
			var stack = new ItemStack(CARD.get());
			CardData.get(stack).ifPresent(data -> data.setType(spell));
			output.accept(stack);
		}
	}
}
