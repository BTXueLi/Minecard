package mod.vemerion.minecard.network;

import com.mojang.serialization.Codec;

import mod.vemerion.minecard.game.Card;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.network.FriendlyByteBuf;

public class MessageUtil {

	public static void encodeCard(FriendlyByteBuf buffer, Card card) {
		// Encode a snapshot so concurrent property changes cannot cause a CME
		var snapshot = new Card(card).setId(card.getId());
		var tag = new CompoundTag();
		tag.put("value", Card.CODEC.encodeStart(NbtOps.INSTANCE, snapshot).getOrThrow());
		buffer.writeNbt(tag);
		buffer.writeInt(card.getId());
	}

	public static Card decodeCard(FriendlyByteBuf buffer) {
		var nbt = buffer.readNbt();
		Card card = Card.CODEC.parse(NbtOps.INSTANCE, nbt.get("value")).getOrThrow();
		card.setId(buffer.readInt());
		return card;
	}

	public static <T> void encode(FriendlyByteBuf buffer, T value, Codec<T> codec) {
		var tag = new CompoundTag();
		tag.put("value", codec.encodeStart(NbtOps.INSTANCE, value).getOrThrow());
		buffer.writeNbt(tag);
	}

	public static <T> T decode(FriendlyByteBuf buffer, Codec<T> codec) {
		var nbt = buffer.readNbt();
		return codec.parse(NbtOps.INSTANCE, nbt.get("value")).getOrThrow();
	}

	private static void onError(String msg) {
	}
}
