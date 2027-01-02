package mod.vemerion.minecard.network;

import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import mod.vemerion.minecard.Main;
import java.util.List;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;

public class AnimationMessage extends ServerToClientMessage {

	public static final CustomPacketPayload.Type<AnimationMessage> TYPE = new CustomPacketPayload.Type<>(
			ResourceLocation.fromNamespaceAndPath(Main.MODID, "animationmessage"));
	public static final StreamCodec<RegistryFriendlyByteBuf, AnimationMessage> STREAM_CODEC = StreamCodec
			.of((buffer, message) -> message.encode(buffer), AnimationMessage::decode);

	@Override
	public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}

	@Override
	public ServerToClientMessage create(FriendlyByteBuf buffer) {
		return decode(buffer);
	}

	private int originId;
	private List<Integer> targets;
	private ResourceLocation animation;

	public AnimationMessage(int originId, List<Integer> targets, ResourceLocation animation) {
		this.originId = originId;
		this.targets = targets;
		this.animation = animation;
	}

	@Override
	public void encode(final FriendlyByteBuf buffer) {
		buffer.writeInt(originId);
		buffer.writeCollection(targets, (b, id) -> b.writeInt(id));
		buffer.writeResourceLocation(animation);
	}

	public static AnimationMessage decode(final FriendlyByteBuf buffer) {
		return new AnimationMessage(buffer.readInt(), buffer.readList(FriendlyByteBuf::readInt),
				buffer.readResourceLocation());
	}

	@Override
	public void handle(GameClient client) {
		client.animation(originId, targets, animation);
	}
}
