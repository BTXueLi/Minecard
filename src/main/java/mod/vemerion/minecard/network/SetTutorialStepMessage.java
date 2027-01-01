package mod.vemerion.minecard.network;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import mod.vemerion.minecard.Main;
import mod.vemerion.minecard.blockentity.GameBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;

public class SetTutorialStepMessage extends ClientToServerMessage {

	public static final CustomPacketPayload.Type<SetTutorialStepMessage> TYPE = new CustomPacketPayload.Type<>(
			ResourceLocation.fromNamespaceAndPath(Main.MODID, "settutorialstepmessage"));
	public static final StreamCodec<RegistryFriendlyByteBuf, SetTutorialStepMessage> STREAM_CODEC = StreamCodec
			.of((buffer, message) -> message.encode(buffer), SetTutorialStepMessage::decode);

	@Override
	public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}

	private int step;

	public SetTutorialStepMessage(BlockPos pos, int step) {
		super(pos);
		this.step = step;
	}

	@Override
	protected void encodeAdditional(FriendlyByteBuf buffer) {
		buffer.writeInt(step);
	}

	public static SetTutorialStepMessage decode(final FriendlyByteBuf buffer) {
		return new SetTutorialStepMessage(buffer.readBlockPos(), buffer.readInt());
	}

	@Override
	protected void handle(GameBlockEntity game, ServerPlayer sender) {
		game.setTutorialStep(sender, step);
	}

	@Override
	protected boolean canAlwaysBeReceived() {
		return true;
	}

}
