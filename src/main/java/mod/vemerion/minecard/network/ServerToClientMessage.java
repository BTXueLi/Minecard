package mod.vemerion.minecard.network;

import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public abstract class ServerToClientMessage implements CustomPacketPayload {

	public abstract void encode(final FriendlyByteBuf buffer);

	public abstract void handle(GameClient client);

	/** Creates a detached copy of the message from its serialized form. */
	public abstract ServerToClientMessage create(FriendlyByteBuf buffer);

	public void handle(final IPayloadContext context) {
		context.enqueueWork(() -> {
			var mc = Minecraft.getInstance();
			if (mc != null && mc.screen instanceof GameClient client) {
				handle(client);
			}
		});
	}
}
