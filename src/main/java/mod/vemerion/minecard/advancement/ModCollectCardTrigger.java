package mod.vemerion.minecard.advancement;

import java.util.Optional;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import mod.vemerion.minecard.Main;
import mod.vemerion.minecard.init.ModAdvancements;
import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.critereon.ContextAwarePredicate;
import net.minecraft.advancements.critereon.EntityPredicate;
import net.minecraft.advancements.critereon.SimpleCriterionTrigger;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;

public class ModCollectCardTrigger extends SimpleCriterionTrigger<ModCollectCardTrigger.Instance> {

	public static final ResourceLocation ID = ResourceLocation.fromNamespaceAndPath(Main.MODID, "collect_card");

	@Override
	public Codec<Instance> codec() {
		return Instance.CODEC;
	}

	public void trigger(ServerPlayer pPlayer, ResourceLocation card) {
		this.trigger(pPlayer, instance -> instance.card.equals(card));
	}

	public static record Instance(Optional<ContextAwarePredicate> player, ResourceLocation card)
			implements SimpleCriterionTrigger.SimpleInstance {

		public static final Codec<Instance> CODEC = RecordCodecBuilder.create(instance -> instance
				.group(EntityPredicate.ADVANCEMENT_CODEC.optionalFieldOf("player").forGetter(Instance::player),
						ResourceLocation.CODEC.fieldOf("card").forGetter(Instance::card))
				.apply(instance, Instance::new));

		public static Criterion<Instance> create(ResourceLocation card) {
			return ModAdvancements.COLLECT_CARD.get().createCriterion(new Instance(Optional.empty(), card));
		}
	}
}
