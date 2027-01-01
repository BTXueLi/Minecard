package mod.vemerion.minecard.lootmodifier;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import mod.vemerion.minecard.capability.CardData;
import mod.vemerion.minecard.game.Cards;
import mod.vemerion.minecard.init.ModItems;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;

public class CardLootModifier extends LootModifier {

	public static final MapCodec<CardLootModifier> CODEC = RecordCodecBuilder
			.mapCodec(instance -> codecStart(instance).apply(instance, CardLootModifier::new));

	public CardLootModifier(LootItemCondition[] ailootcondition) {
		super(ailootcondition);
	}

	@Override
	public MapCodec<? extends IGlobalLootModifier> codec() {
		return CODEC;
	}

	@Override
	protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
		var type = context.getParam(LootContextParams.THIS_ENTITY).getType();
		if (!Cards.isAllowed(type)
				|| context.getRandom().nextFloat() >= Cards.getInstance(false).get(type).getDropChance())
			return generatedLoot;

		var card = ModItems.CARD.get().getDefaultInstance();
		CardData.get(card).ifPresent(data -> data.setType(type));
		generatedLoot.add(card);
		return generatedLoot;
	}
}
