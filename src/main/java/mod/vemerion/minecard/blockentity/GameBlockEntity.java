package mod.vemerion.minecard.blockentity;

import net.minecraft.core.HolderLookup;
import net.minecraft.network.chat.Component;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import mod.vemerion.minecard.Main;
import mod.vemerion.minecard.advancement.ModFinishGameTrigger;
import mod.vemerion.minecard.capability.CardData;
import mod.vemerion.minecard.capability.DeckData;
import mod.vemerion.minecard.capability.PlayerStats;
import mod.vemerion.minecard.capability.StatsData;
import mod.vemerion.minecard.game.AIPlayer;
import mod.vemerion.minecard.game.AdditionalCardData;
import mod.vemerion.minecard.game.Card;
import mod.vemerion.minecard.game.CardType;
import mod.vemerion.minecard.game.Cards;
import mod.vemerion.minecard.game.GameState;
import mod.vemerion.minecard.game.PlayerState;
import mod.vemerion.minecard.game.Receiver;
import mod.vemerion.minecard.helper.Helper;
import mod.vemerion.minecard.init.ModAdvancements;
import mod.vemerion.minecard.init.ModBlockEntities;
import mod.vemerion.minecard.init.ModItems;
import mod.vemerion.minecard.network.GameOverMessage;
import mod.vemerion.minecard.network.Network;
import mod.vemerion.minecard.network.NewTurnMessage;
import mod.vemerion.minecard.network.OpenGameMessage;
import mod.vemerion.minecard.network.SetResourcesMessage;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.network.PacketDistributor;
import net.minecraft.core.registries.BuiltInRegistries;

public class GameBlockEntity extends BlockEntity {

	private static final int START_HAND_SIZE = 5;

	private GameState state;
	private Set<UUID> receivers;
	private Map<UUID, AIPlayer> ais = new HashMap<>();

	// Sub thread that runs card ability in playCard() that will block on ability
	// choice. Sub thread and main thread will never run at the same time, to reduce
	// need for synchronization to a minimum
	private Thread thread;

	public GameBlockEntity(BlockPos pWorldPosition, BlockState pBlockState) {
		super(ModBlockEntities.GAME.get(), pWorldPosition, pBlockState);
		receivers = new HashSet<>();
		state = new GameState();
	}

	@Override
	public void setLevel(Level pLevel) {
		super.setLevel(pLevel);
		state.setLevel(pLevel);
	}

	public void tick() {
		for (var ai : ais.values()) {
			ai.tick();
			if (state.isGameOver())
				break;
		}

		if (state.isGameOver()) {
			if (isTutorial()) {
				advancement(ModFinishGameTrigger.Type.COMPLETE_TUTORIAL, s -> true);
			} else {
				if (!ais.isEmpty()) {
					advancement(ModFinishGameTrigger.Type.WIN_AI, s -> !s.isGameOver());
				}
				advancement(ModFinishGameTrigger.Type.WIN_GAME, s -> !s.isGameOver());
				gameOverStats();
			}

			for (var receiver : getReceivers()) {
				receiver.receiver(new GameOverMessage());
			}

			state = new GameState();
			state.setLevel(level);
			ais.clear();
			receivers.clear();
			setChanged();
		}
	}

	private void advancement(ModFinishGameTrigger.Type type, Predicate<PlayerState> test) {
		for (var playerState : state.getPlayerStates()) {
			if (test.test(playerState) && level.getPlayerByUUID(playerState.getId()) instanceof ServerPlayer player) {
				ModAdvancements.FINISH_GAME.get().trigger(player, type);
			}
		}
	}

	private void gameOverStats() {
		for (var playerState : state.getPlayerStates()) {
			StatsData.inc(level, playerState.getId(),
					playerState.isGameOver() ? PlayerStats.Key.LOSSES : PlayerStats.Key.WINS,
					Optional.of(state.getEnemyPlayerState(playerState.getId()).getId()));
			StatsData.inc(level, playerState.getId(),
					playerState.isGameOver() ? PlayerStats.Key.LOSSES : PlayerStats.Key.WINS, Optional.empty());
		}
	}

	private boolean isThreadActive() {
		return thread != null && thread.isAlive();
	}

	public boolean canReceiveMessage(ServerPlayer player) {
		return state.getPlayerStates().size() > 1;
	}

	public boolean isPlayerTurn(ServerPlayer player) {
		return state.getCurrentPlayer().equals(player.getUUID());
	}

	public boolean isTutorial() {
		return state.isTutorial();
	}

	public void setTutorialStep(ServerPlayer sender, int step) {
		if (state.getPlayerStates().stream().noneMatch(s -> s.getId().equals(sender.getUUID()))) {
			return;
		}
		state.setTutorialStep(step);
	}

	public void endTurn() {
		if (isThreadActive() || state.isMulligan())
			return;

		StatsData.inc(level, state.getCurrentPlayer(), PlayerStats.Key.TURNS_ENDED, Optional.empty());

		state.endTurn(getReceivers());
		var current = state.getCurrentPlayerState();
		for (var receiver : getReceivers()) {
			receiver.receiver(new NewTurnMessage(state.getCurrentPlayer()));
			receiver.receiver(new SetResourcesMessage(state.getCurrentPlayer(), current.getResources(),
					current.getMaxResources()));
		}

		setChanged();
	}

	public void playCard(int card, int leftId) {
		if (isThreadActive() || state.isMulligan())
			return;

		thread = new Thread(() -> {
			state.getChoice().setActive(true);
			state.getCurrentPlayerState().playCard(getReceivers(), card, leftId);
			state.getChoice().setActive(false);
			state.getChoice().wakeMain();
		});
		thread.start();
		state.getChoice().mainWaiting();

		setChanged();
	}

	public void attack(int attacker, int target) {
		if (isThreadActive() || state.isMulligan())
			return;

		state.attack(getReceivers(), attacker, target);

		setChanged();
	}

	public void choice(int selected) {
		if (!isThreadActive() || state.isMulligan())
			return;

		state.choice(getReceivers(), selected);
	}

	public void closeGame(ServerPlayer sender) {
		receivers.remove(sender.getUUID());
	}

	public void performMulligan(UUID sender, Set<Integer> cards) {
		var playerState = state.getYourPlayerState(sender);
		if (playerState != null)
			playerState.performMulligan(getReceivers(), cards);
	}

	private List<Receiver> getReceivers() {
		var list = new ArrayList<Receiver>();
		for (var id : receivers) {
			if (AIPlayer.isAi(id)) {
				list.add(new Receiver.AI(ais.get(id)));
			} else {
				var player = level.getPlayerByUUID(id);
				if (player != null) {
					list.add(new Receiver.Player((ServerPlayer) player));
				}
			}
		}
		return list;
	}

	public boolean playersPresent() {
		for (var playerState : state.getPlayerStates())
			if (!receivers.contains(playerState.getId()))
				return false;
		return true;
	}

	public void open(ServerPlayer player, ItemStack stack) {
		var id = player.getUUID();
		if (state.getPlayerStates().size() > 1) {
			receivers.add(player.getUUID());
			Network.sendToPlayer(player, createOpenGameMessage(id));
			Network.sendToPlayer(player,
					new NewTurnMessage(state.getCurrentPlayer()));
			if (isThreadActive() && state.getCurrentPlayer().equals(id)) {
				state.getChoice().resend(new Receiver.Player(player));
			}
		} else if (stack.is(ItemTags.PLANKS)) {
			startTutorial(player);
			setChanged();
		} else if (stack.is(ModItems.DECK.get())
				&& state.getPlayerStates().stream().noneMatch(s -> s.getId().equals(player.getUUID()))) {
			addRealPlayer(player, stack);
			setChanged();
		} else if (stack.is(Items.REDSTONE)
				&& state.getPlayerStates().stream().noneMatch(s -> AIPlayer.isAi(s.getId()))) {
			// Single player: join with the full deck the player is carrying, then add the AI.
			if (state.getPlayerStates().stream().noneMatch(s -> s.getId().equals(id))) {
				var deck = findDeck(player);
				if (deck.isEmpty()) {
					player.sendSystemMessage(Component.translatable(Helper.chat("not_enough_cards")));
					return;
				}
				addRealPlayer(player, deck);
			}
			if (state.getPlayerStates().stream().anyMatch(s -> s.getId().equals(id))) {
				addAIPlayer();
			}
			setChanged();
		} else {
			player.sendSystemMessage(Component.translatable(Helper.chat("game_interactions")));
		}
	}

	private ItemStack findDeck(Player player) {
		for (var held : List.of(player.getMainHandItem(), player.getOffhandItem())) {
			if (isFullDeck(held))
				return held;
		}
		for (var item : player.getInventory().items) {
			if (isFullDeck(item))
				return item;
		}
		return ItemStack.EMPTY;
	}

	private boolean isFullDeck(ItemStack stack) {
		if (!stack.is(ModItems.DECK.get()))
			return false;
		var data = DeckData.get(stack);
		if (data.isEmpty())
			return false;
		for (int i = 0; i < data.get().getSlots(); i++) {
			if (data.get().getStackInSlot(i).isEmpty())
				return false;
		}
		return true;
	}

	private void startTutorial(ServerPlayer player) {
		state = new GameState();
		state.setLevel(level);
		ais.clear();
		receivers.clear();
		ais.put(AIPlayer.ID_1, new AIPlayer(this, AIPlayer.ID_1));
		receivers.add(AIPlayer.ID_1);

		state.setTutorialStep(0);

		addPlayer(player.getUUID(), IntStream.range(0, 10).mapToObj(i -> Cards.TUTORIAL_CARD_TYPE.create())
				.collect(Collectors.toCollection(() -> new ArrayList<>())));
		addPlayer(AIPlayer.ID_1, IntStream.range(0, 10).mapToObj(i -> Cards.TUTORIAL_CARD_TYPE.create())
				.collect(Collectors.toCollection(() -> new ArrayList<>())));
	}

	private void addPlayer(UUID id, List<Card> deck) {
		Collections.shuffle(deck);
		List<Card> hand = new ArrayList<>();
		for (int i = 0; i < START_HAND_SIZE; i++) {
			hand.add(deck.remove(deck.size() - 1));
		}

		List<Card> board = new ArrayList<>();
		var playerCard = Cards.getInstance(false).get(EntityType.PLAYER).create();
		playerCard.setAdditionalData(new AdditionalCardData.IdData(id));
		if (state.isTutorial())
			playerCard.setHealth(1);
		board.add(playerCard);

		var playerState = new PlayerState(id, deck, hand, board, new ArrayList<>(), 1, 1, true);
		playerState.setGame(state);
		state.getPlayerStates().add(playerState);
		receivers.add(id);

		// Once both sides are present, open the game screen for every participant
		if (state.getPlayerStates().size() > 1) {
			for (var receiver : getReceivers()) {
				receiver.receiver(createOpenGameMessage(receiver.getId()));
				receiver.receiver(new NewTurnMessage(state.getCurrentPlayer()));
			}
		}
	}

	public void addAIPlayer() {
		List<Card> deck = new ArrayList<>();

		var entities = BuiltInRegistries.ENTITY_TYPE.stream().toList();

		while (deck.size() < DeckData.CAPACITY) {
			int i = level.random.nextInt(entities.size());
			for (var entity : entities) {
				if (i == 0) {
					if (Cards.isAllowed(entity)) {
						deck.add(Cards.getInstance(false).get(entity).create());
					}
					break;
				}
				i--;
			}
		}

		var id = ais.isEmpty() ? AIPlayer.ID_1 : AIPlayer.ID_2;
		ais.put(id, new AIPlayer(this, id));
		receivers.add(id);
		addPlayer(id, deck);
	}

	private void addRealPlayer(ServerPlayer player, ItemStack stack) {
		var id = player.getUUID();
		DeckData.get(stack).ifPresent(data -> {
			List<Card> deck = new ArrayList<>();
			Map<CardType, Integer> counts = new HashMap<>();

			for (int i = 0; i < data.getSlots(); i++) {
				var item = data.getStackInSlot(i);
				if (item.isEmpty()) {
					player.sendSystemMessage(Component.translatable(Helper.chat("not_enough_cards")));
					return;
				}
				CardData.getType(item).ifPresent(type -> {
					var cardType = Cards.getInstance(false).get(type);
					counts.merge(cardType, 1, Integer::sum);
					deck.add(cardType.create());
				});
			}

			for (var entry : counts.entrySet()) {
				var max = entry.getKey().getDeckCount();
				if (entry.getValue() > max) {
					player.sendSystemMessage(Component.translatable(Helper.chat("too_many_duplicates"),
							entry.getKey().getType().getDescription(), max));
					return;
				}
			}

			addPlayer(id, deck);
		});
	}

	private OpenGameMessage createOpenGameMessage(UUID id) {
		var state1 = state.getPlayerStates().get(0);
		var state2 = state.getPlayerStates().get(1);

		var stats = StatsData.get(level, id).orElse(new PlayerStats());
		return new OpenGameMessage(
				List.of(state1.toMessage(!state1.getId().equals(id)), state2.toMessage(!state2.getId().equals(id))),
				state.getTutorialStep(),
				state.getHistory().stream().map(e -> e.censor(id, state.isSpectator(id))).toList(), stats,
				stats.getNames(level), getBlockPos());
	}

	@Override
	protected void saveAdditional(CompoundTag tag, HolderLookup.Provider provider) {
		super.saveAdditional(tag, provider);

		tag.put("game", GameState.CODEC.encodeStart(NbtOps.INSTANCE, state).resultOrPartial(s -> {
			Main.LOGGER.error("Unable to save game state: " + s);
		}).orElseThrow());
	}

	@Override
	protected void loadAdditional(CompoundTag tag, HolderLookup.Provider provider) {
		super.loadAdditional(tag, provider);

		if (tag.contains("game")) {
			GameState.CODEC.parse(NbtOps.INSTANCE, tag.get("game")).result().ifPresentOrElse(s -> state = s,
					() -> Main.LOGGER
							.error("Unable to load game state, will reset game state (maybe the format has changed?)"));

			// Initialize AI player is necessary
			for (var playerState : state.getPlayerStates()) {
				var id = playerState.getId();
				if (!AIPlayer.isAi(id))
					continue;

				var ai = new AIPlayer(this, id);
				ais.put(id, ai);
				receivers.add(id);

				// Notify AI that game has started
				if (state.getPlayerStates().size() > 1) {
					var receiver = new Receiver.AI(ai);
					receiver.receiver(createOpenGameMessage(receiver.getId()));
					receiver.receiver(new NewTurnMessage(state.getCurrentPlayer()));
				}
			}
		}

	}

	@Override
	public void onChunkUnloaded() {
		exit();
		super.onChunkUnloaded();
	}

	public void exit() {
		if (isThreadActive()) {
			state.getChoice().setActive(false);
			state.getChoice().respond(getReceivers(), -1);
			setChanged();
		}
	}
}