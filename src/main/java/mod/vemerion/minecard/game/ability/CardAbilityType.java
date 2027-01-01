package mod.vemerion.minecard.game.ability;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;


public class CardAbilityType<T extends CardAbility> {
	private final MapCodec<T> codec;

	public CardAbilityType(Codec<T> codec) {
		this(MapCodec.assumeMapUnsafe(codec));
		}

		public CardAbilityType(MapCodec<T> codec) {
		this.codec = codec;
	}	MapCodec<T> codec() {
		return codec;
	}
}
