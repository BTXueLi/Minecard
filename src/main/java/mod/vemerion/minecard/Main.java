package mod.vemerion.minecard;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import mod.vemerion.minecard.capability.CardData;
import mod.vemerion.minecard.capability.StatsData;
import mod.vemerion.minecard.init.ModAdvancements;
import mod.vemerion.minecard.init.ModBlockEntities;
import mod.vemerion.minecard.init.ModBlocks;
import mod.vemerion.minecard.init.ModCardAbilities;
import mod.vemerion.minecard.init.ModCardConditions;
import mod.vemerion.minecard.init.ModCardOperators;
import mod.vemerion.minecard.init.ModCardSelectionMethods;
import mod.vemerion.minecard.init.ModCardVariables;
import mod.vemerion.minecard.init.ModEntities;
import mod.vemerion.minecard.init.ModItems;
import mod.vemerion.minecard.init.ModLootModifiers;
import mod.vemerion.minecard.init.ModMenus;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(Main.MODID)
public class Main {
	public static final String MODID = "minecard";

	public static final Logger LOGGER = LogUtils.getLogger();

	public Main(IEventBus bus) {
		ModLootModifiers.LOOT_MODIFIERS.register(bus);
		ModItems.ITEMS.register(bus);
		ModItems.CREATIVE_MODE_TABS.register(bus);
		ModBlockEntities.BLOCK_ENTITIES.register(bus);
		ModBlocks.BLOCKS.register(bus);
		ModMenus.MENUS.register(bus);
		ModCardAbilities.CARD_ABILITIES.register(bus);
		ModCardConditions.CARD_CONDITIONS.register(bus);
		ModEntities.ENTITIES.register(bus);
		ModCardVariables.CARD_VARIABLES.register(bus);
		ModCardOperators.CARD_OPERATORS.register(bus);
		ModCardSelectionMethods.CARD_SELECTION_METHODS.register(bus);
		CardData.DATA_COMPONENTS.register(bus);
		StatsData.ATTACHMENT_TYPES.register(bus);

		ModAdvancements.TRIGGERS.register(bus);
	}
}
