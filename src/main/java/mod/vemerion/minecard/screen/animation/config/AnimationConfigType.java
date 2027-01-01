package mod.vemerion.minecard.screen.animation.config;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;


public class AnimationConfigType<T extends AnimationConfig> {
	private final MapCodec<T> codec;

	public AnimationConfigType(Codec<T> codec) {
		this(MapCodec.assumeMapUnsafe(codec));
		}

		public AnimationConfigType(MapCodec<T> codec) {
		this.codec = codec;
	}	MapCodec<T> codec() {
		return codec;
	}
}
