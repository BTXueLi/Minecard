package mod.vemerion.minecard.datagen;

import java.util.List;
import java.util.Set;

import mod.vemerion.minecard.Main;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.EventBusSubscriber.Bus;
import net.neoforged.neoforge.common.data.AdvancementProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(bus = Bus.MOD, modid = Main.MODID)
public class EventSubscriber {

	@SubscribeEvent
	public static void onGatherData(GatherDataEvent event) {
		PackOutput output = event.getGenerator().getPackOutput();
		var lookup = event.getLookupProvider();
		ExistingFileHelper existingFileHelper = event.getExistingFileHelper();

		if (event.includeServer()) {
			event.addProvider(new ModLootModifierProvider(output, lookup));
			event.addProvider(new ModRecipeProvider(output, lookup));
			event.addProvider(new ModBlockTagsProvider(output, lookup, existingFileHelper));
			event.addProvider(new ModCardProvider(output));
			event.addProvider(new ModCardPropertyProvider(output));
			event.addProvider(new AdvancementProvider(output, lookup, existingFileHelper,
					List.of(new ModAdvancementProvider())));
			event.addProvider(new LootTableProvider(output, Set.of(),
					List.of(new LootTableProvider.SubProviderEntry(ModBlockLootTables::new,
							LootContextParamSets.BLOCK)),
					lookup));
		}
		if (event.includeClient()) {
			event.addProvider(new ModItemModelProvider(output, existingFileHelper));
			event.addProvider(new ModLanguageProvider(output));
			event.addProvider(new ModBlockStateProvider(output, existingFileHelper));
			event.addProvider(new ModAnimationConfigProvider(output));
		}
	}
}
