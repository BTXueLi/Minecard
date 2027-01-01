package mod.vemerion.minecard.init;

import mod.vemerion.minecard.Main;
import mod.vemerion.minecard.screen.animation.config.AnimationConfig;
import mod.vemerion.minecard.screen.animation.config.AnimationConfigType;
import mod.vemerion.minecard.screen.animation.config.BlockAnimationConfig;
import mod.vemerion.minecard.screen.animation.config.EnderDragonAnimationConfig;
import mod.vemerion.minecard.screen.animation.config.EntityAnimationConfig;
import mod.vemerion.minecard.screen.animation.config.ExplosionAnimationConfig;
import mod.vemerion.minecard.screen.animation.config.GlowAnimationConfig;
import mod.vemerion.minecard.screen.animation.config.NoAnimationConfig;
import mod.vemerion.minecard.screen.animation.config.PotionAnimationConfig;
import mod.vemerion.minecard.screen.animation.config.SplashAnimationConfig;
import mod.vemerion.minecard.screen.animation.config.ThrowItemAnimationConfig;
import mod.vemerion.minecard.screen.animation.config.WitherAnimationConfig;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

public class ModAnimationConfigs {
	private static final ResourceLocation REGISTRY_NAME = ResourceLocation.fromNamespaceAndPath(Main.MODID, "animation_configs");

	public static final DeferredRegister<AnimationConfigType<?>> ANIMATION_CONFIGS = DeferredRegister
			.create(REGISTRY_NAME, Main.MODID);

	private static final Registry<AnimationConfigType<?>> REGISTRY = ANIMATION_CONFIGS.makeRegistry(builder -> {});

	public static Registry<AnimationConfigType<?>> getRegistry() {
		return REGISTRY;
	}

	public static final DeferredHolder<AnimationConfigType<?>, AnimationConfigType<? extends AnimationConfig>> NO_ANIMATION_CONFIG = ANIMATION_CONFIGS
			.register("no_animation_config", () -> new AnimationConfigType<NoAnimationConfig>(NoAnimationConfig.CODEC));
	public static final DeferredHolder<AnimationConfigType<?>, AnimationConfigType<? extends AnimationConfig>> THROW_ITEM = ANIMATION_CONFIGS
			.register("throw_item",
					() -> new AnimationConfigType<ThrowItemAnimationConfig>(ThrowItemAnimationConfig.CODEC));
	public static final DeferredHolder<AnimationConfigType<?>, AnimationConfigType<? extends AnimationConfig>> GLOW = ANIMATION_CONFIGS
			.register("glow", () -> new AnimationConfigType<GlowAnimationConfig>(GlowAnimationConfig.CODEC));
	public static final DeferredHolder<AnimationConfigType<?>, AnimationConfigType<? extends AnimationConfig>> POTION = ANIMATION_CONFIGS
			.register("potion", () -> new AnimationConfigType<PotionAnimationConfig>(PotionAnimationConfig.CODEC));
	public static final DeferredHolder<AnimationConfigType<?>, AnimationConfigType<? extends AnimationConfig>> EXPLOSION = ANIMATION_CONFIGS
			.register("explosion",
					() -> new AnimationConfigType<ExplosionAnimationConfig>(ExplosionAnimationConfig.CODEC));
	public static final DeferredHolder<AnimationConfigType<?>, AnimationConfigType<? extends AnimationConfig>> CHARGE = ANIMATION_CONFIGS
			.register("charge", () -> new AnimationConfigType<EntityAnimationConfig>(EntityAnimationConfig.CODEC));
	public static final DeferredHolder<AnimationConfigType<?>, AnimationConfigType<? extends AnimationConfig>> ENDER_DRAGON = ANIMATION_CONFIGS
			.register("ender_dragon",
					() -> new AnimationConfigType<EnderDragonAnimationConfig>(EnderDragonAnimationConfig.CODEC));
	public static final DeferredHolder<AnimationConfigType<?>, AnimationConfigType<? extends AnimationConfig>> SPLASH = ANIMATION_CONFIGS
			.register("splash", () -> new AnimationConfigType<SplashAnimationConfig>(SplashAnimationConfig.CODEC));
	public static final DeferredHolder<AnimationConfigType<?>, AnimationConfigType<? extends AnimationConfig>> WITHER = ANIMATION_CONFIGS
			.register("wither", () -> new AnimationConfigType<WitherAnimationConfig>(WitherAnimationConfig.CODEC));
	public static final DeferredHolder<AnimationConfigType<?>, AnimationConfigType<? extends AnimationConfig>> BLOCK = ANIMATION_CONFIGS
			.register("block", () -> new AnimationConfigType<BlockAnimationConfig>(BlockAnimationConfig.CODEC));

}
