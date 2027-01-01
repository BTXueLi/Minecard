package mod.vemerion.minecard.init;

import mod.vemerion.minecard.Main;
import mod.vemerion.minecard.advancement.ModCollectCardTrigger;
import mod.vemerion.minecard.advancement.ModFinishGameTrigger;
import mod.vemerion.minecard.advancement.ModGameTrigger;
import net.minecraft.advancements.CriterionTrigger;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModAdvancements {
	public static final DeferredRegister<CriterionTrigger<?>> TRIGGERS = DeferredRegister
			.create(Registries.TRIGGER_TYPE, Main.MODID);

	public static final DeferredHolder<CriterionTrigger<?>, ModFinishGameTrigger> FINISH_GAME = TRIGGERS
			.register("finish_game", ModFinishGameTrigger::new);
	public static final DeferredHolder<CriterionTrigger<?>, ModGameTrigger> GAME = TRIGGERS.register("game",
			ModGameTrigger::new);
	public static final DeferredHolder<CriterionTrigger<?>, ModCollectCardTrigger> COLLECT_CARD = TRIGGERS
			.register("collect_card", ModCollectCardTrigger::new);
}
