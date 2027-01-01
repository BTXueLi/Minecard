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

public class ModGameTrigger extends SimpleCriterionTrigger<ModGameTrigger.Instance> {

	public static final ResourceLocation ID = ResourceLocation.fromNamespaceAndPath(Main.MODID, "game");

	@Override
	public Codec<Instance> codec() {
		return Instance.CODEC;
	}

	public void trigger(ServerPlayer pPlayer, ResourceLocation id) {
		this.trigger(pPlayer, instance -> instance.id.equals(id));
	}

	public static record Instance(Optional<ContextAwarePredicate> player, ResourceLocation id)
			implements SimpleCriterionTrigger.SimpleInstance {

		public static final Codec<Instance> CODEC = RecordCodecBuilder.create(instance -> instance
				.group(EntityPredicate.ADVANCEMENT_CODEC.optionalFieldOf("player").forGetter(Instance::player),
						ResourceLocation.CODEC.fieldOf("id").forGetter(Instance::id))
				.apply(instance, Instance::new));

		public static Criterion<Instance> create(ResourceLocation id) {
			return ModAdvancements.GAME.get().createCriterion(new Instance(Optional.empty(), id));
		}
	}
}
