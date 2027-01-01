package mod.vemerion.minecard.advancement;

import java.util.Optional;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import mod.vemerion.minecard.Main;
import mod.vemerion.minecard.game.GameUtil;
import mod.vemerion.minecard.init.ModAdvancements;
import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.critereon.ContextAwarePredicate;
import net.minecraft.advancements.critereon.EntityPredicate;
import net.minecraft.advancements.critereon.SimpleCriterionTrigger;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;

public class ModFinishGameTrigger extends SimpleCriterionTrigger<ModFinishGameTrigger.Instance> {

	public static final Codec<Type> TYPE_CODEC = GameUtil.enumCodec(Type.class, Type::getName);

	public static enum Type {
		COMPLETE_TUTORIAL("complete_tutorial"), WIN_GAME("win_game"), WIN_AI("win_ai");

		private final String name;

		private Type(String name) {
			this.name = name;
		}

		public String getName() {
			return name;
		}
	}

	public static final ResourceLocation ID = ResourceLocation.fromNamespaceAndPath(Main.MODID, "finish_game");

	@Override
	public Codec<Instance> codec() {
		return Instance.CODEC;
	}

	public void trigger(ServerPlayer pPlayer, Type type) {
		this.trigger(pPlayer, instance -> instance.type.equals(type));
	}

	public static record Instance(Optional<ContextAwarePredicate> player, Type type)
			implements SimpleCriterionTrigger.SimpleInstance {

		public static final Codec<Instance> CODEC = RecordCodecBuilder.create(instance -> instance
				.group(EntityPredicate.ADVANCEMENT_CODEC.optionalFieldOf("player").forGetter(Instance::player),
						TYPE_CODEC.fieldOf("type").forGetter(Instance::type))
				.apply(instance, Instance::new));

		public static Criterion<Instance> create(Type type) {
			return ModAdvancements.FINISH_GAME.get().createCriterion(new Instance(Optional.empty(), type));
		}
	}
}
