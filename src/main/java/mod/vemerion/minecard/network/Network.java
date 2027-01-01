package mod.vemerion.minecard.network;

import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

public class Network {
	private static final String PROTOCOL_VERSION = "1";

	public static void register(RegisterPayloadHandlersEvent event) {
		PayloadRegistrar registrar = event.registrar(PROTOCOL_VERSION);

		registrar.playToClient(OpenGameMessage.TYPE, OpenGameMessage.STREAM_CODEC, ServerToClientMessage::handle);
		registrar.playToClient(NewTurnMessage.TYPE, NewTurnMessage.STREAM_CODEC, ServerToClientMessage::handle);
		registrar.playToServer(EndTurnMessage.TYPE, EndTurnMessage.STREAM_CODEC, ClientToServerMessage::handle);
		registrar.playToClient(SetResourcesMessage.TYPE, SetResourcesMessage.STREAM_CODEC,
				ServerToClientMessage::handle);
		registrar.playToServer(PlayCardMessage.TYPE, PlayCardMessage.STREAM_CODEC, ClientToServerMessage::handle);
		registrar.playToClient(PlaceCardMessage.TYPE, PlaceCardMessage.STREAM_CODEC, ServerToClientMessage::handle);
		registrar.playToServer(AttackMessage.TYPE, AttackMessage.STREAM_CODEC, ClientToServerMessage::handle);
		registrar.playToClient(DrawCardsMessage.TYPE, DrawCardsMessage.STREAM_CODEC, ServerToClientMessage::handle);
		registrar.playToClient(GameOverMessage.TYPE, GameOverMessage.STREAM_CODEC, ServerToClientMessage::handle);
		registrar.playToClient(CombatMessage.TYPE, CombatMessage.STREAM_CODEC, ServerToClientMessage::handle);
		registrar.playToClient(UpdateCardTypesMessage.TYPE, UpdateCardTypesMessage.STREAM_CODEC,
				(message, context) -> message.handle(context));
		registrar.playToClient(SetPropertiesMessage.TYPE, SetPropertiesMessage.STREAM_CODEC,
				ServerToClientMessage::handle);
		registrar.playToServer(CloseGameMessage.TYPE, CloseGameMessage.STREAM_CODEC, ClientToServerMessage::handle);
		registrar.playToClient(UpdateCardsMessage.TYPE, UpdateCardsMessage.STREAM_CODEC, ServerToClientMessage::handle);
		registrar.playToClient(AnimationMessage.TYPE, AnimationMessage.STREAM_CODEC, ServerToClientMessage::handle);
		registrar.playToClient(UpdateDecksMessage.TYPE, UpdateDecksMessage.STREAM_CODEC,
				ServerToClientMessage::handle);
		registrar.playToClient(PlayerChoiceMessage.TYPE, PlayerChoiceMessage.STREAM_CODEC,
				ServerToClientMessage::handle);
		registrar.playToServer(PlayerChoiceResponseMessage.TYPE, PlayerChoiceResponseMessage.STREAM_CODEC,
				ClientToServerMessage::handle);
		registrar.playToServer(SetTutorialStepMessage.TYPE, SetTutorialStepMessage.STREAM_CODEC,
				ClientToServerMessage::handle);
		registrar.playToClient(HistoryMessage.TYPE, HistoryMessage.STREAM_CODEC, ServerToClientMessage::handle);
		registrar.playToServer(PerformMulliganMessage.TYPE, PerformMulliganMessage.STREAM_CODEC,
				ClientToServerMessage::handle);
		registrar.playToClient(MulliganDoneMessage.TYPE, MulliganDoneMessage.STREAM_CODEC,
				ServerToClientMessage::handle);
		registrar.playToClient(UpdateCardPropertiesMessage.TYPE, UpdateCardPropertiesMessage.STREAM_CODEC,
				(message, context) -> message.handle(context));
		registrar.playToClient(StatMessage.TYPE, StatMessage.STREAM_CODEC, ServerToClientMessage::handle);
	}

	public static void sendToServer(CustomPacketPayload payload) {
		PacketDistributor.sendToServer(payload);
	}

	public static void sendToPlayer(ServerPlayer player, CustomPacketPayload payload) {
		PacketDistributor.sendToPlayer(player, payload);
	}

	public static void sendToAll(CustomPacketPayload payload) {
		PacketDistributor.sendToAllPlayers(payload);
	}
}
