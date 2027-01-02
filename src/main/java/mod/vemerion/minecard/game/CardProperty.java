package mod.vemerion.minecard.game;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import mod.vemerion.minecard.Main;
import mod.vemerion.minecard.game.ability.CardAbility;
import mod.vemerion.minecard.game.ability.NoCardAbility;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

public class CardProperty {
	public static final ResourceLocation TAUNT = ResourceLocation.fromNamespaceAndPath(Main.MODID, "taunt");
	public static final ResourceLocation CHARGE = ResourceLocation.fromNamespaceAndPath(Main.MODID, "charge");
	public static final ResourceLocation STEALTH = ResourceLocation.fromNamespaceAndPath(Main.MODID, "stealth");
	public static final ResourceLocation FREEZE = ResourceLocation.fromNamespaceAndPath(Main.MODID, "freeze");
	public static final ResourceLocation SHIELD = ResourceLocation.fromNamespaceAndPath(Main.MODID, "shield");
	public static final ResourceLocation BURN = ResourceLocation.fromNamespaceAndPath(Main.MODID, "burn");
	public static final ResourceLocation SPECIAL = ResourceLocation.fromNamespaceAndPath(Main.MODID, "special");
	public static final ResourceLocation BABY = ResourceLocation.fromNamespaceAndPath(Main.MODID, "baby");
	public static final ResourceLocation THORNS = ResourceLocation.fromNamespaceAndPath(Main.MODID, "thorns");
	public static final ResourceLocation POISON = ResourceLocation.fromNamespaceAndPath(Main.MODID, "poison");
	public static final ResourceLocation UNDEAD = ResourceLocation.fromNamespaceAndPath(Main.MODID, "undead");
	public static final ResourceLocation READY = ResourceLocation.fromNamespaceAndPath(Main.MODID, "ready");
	public static final ResourceLocation ADVANCEMENT_COUNTER = ResourceLocation.fromNamespaceAndPath(Main.MODID, "advancement_counter");
	public static final ResourceLocation ECHO = ResourceLocation.fromNamespaceAndPath(Main.MODID, "echo");

	public static final Codec<CardProperty> CODEC = Codec.lazyInitialized(
					() -> RecordCodecBuilder
							.create(instance -> instance
									.group(ItemStack.OPTIONAL_CODEC.fieldOf("item").forGetter(CardProperty::getItem),
											GameUtil.SafeOptionalCodec
													.defaulted("ability", CardAbility.CODEC,
															NoCardAbility.NO_CARD_ABILITY)
													.forGetter(CardProperty::getAbility))
									.apply(instance, CardProperty::new)));

	public static final Codec<Map<ResourceLocation, Integer>> CODEC_MAP = GameUtil
			.toMutable(Codec.unboundedMap(ResourceLocation.CODEC, Codec.INT));

	/** Each decoded card gets its own mutable map when the field is absent. */
	public static final MapCodec<Map<ResourceLocation, Integer>> FIELD_CODEC = CODEC_MAP.optionalFieldOf("properties")
			.xmap(optional -> optional.orElseGet(HashMap::new),
					map -> map.isEmpty() ? Optional.empty() : Optional.of(map));

	private ItemStack item;
	private CardAbility ability;

	public CardProperty(ItemStack item, CardAbility ability) {
		this.item = item;
		this.ability = ability;
	}

	public ItemStack getItem() {
		return item;
	}

	public CardAbility getAbility() {
		return ability;
	}

	public static String getTextKey(ResourceLocation rl) {
		return "card_property." + rl.getNamespace() + "." + rl.getPath();
	}

	public static String getDescriptionKey(ResourceLocation rl) {
		return "card_property." + rl.getNamespace() + "." + rl.getPath() + ".description";
	}
}
