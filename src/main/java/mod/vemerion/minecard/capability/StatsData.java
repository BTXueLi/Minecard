package mod.vemerion.minecard.capability;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import com.mojang.serialization.Codec;

import mod.vemerion.minecard.Main;
import mod.vemerion.minecard.game.GameUtil;
import mod.vemerion.minecard.network.StatMessage;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.UUIDUtil;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.common.util.INBTSerializable;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

// Player might not be online while stats need to be updated, so the data is attached to the level instead of the player
public class StatsData implements INBTSerializable<CompoundTag> {

	public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES = DeferredRegister
			.create(NeoForgeRegistries.Keys.ATTACHMENT_TYPES, Main.MODID);

	public static final DeferredHolder<AttachmentType<?>, AttachmentType<StatsData>> PLAYER_STATS = ATTACHMENT_TYPES
			.register("playerstats", () -> AttachmentType.serializable(StatsData::new).build());

	public static final Codec<Map<UUID, PlayerStats>> MAP_CODEC = GameUtil.mapCodec(UUIDUtil.CODEC,
			PlayerStats.CODEC);

	private Map<UUID, PlayerStats> stats;

	public StatsData() {
		stats = new HashMap<>();
	}

	private PlayerStats get(UUID player) {
		return stats.computeIfAbsent(player, uuid -> new PlayerStats());
	}

	public static Optional<PlayerStats> get(Level level, UUID player) {
		return get(level).map(data -> data.get(player));
	}

	private static Optional<StatsData> get(Level level) {
		if (level == null || level.getServer() == null)
			return Optional.empty();
		return Optional.of(level.getServer().getLevel(Level.OVERWORLD).getData(PLAYER_STATS));
	}

	public static void inc(Level level, UUID player, ResourceLocation id, Optional<UUID> enemy) {
		get(level).ifPresent(data -> {
			var key = new PlayerStats.Key(id, enemy);
			var value = data.get(player).inc(key);

			if (level.getPlayerByUUID(player) instanceof ServerPlayer serverPlayer) {
				PacketDistributor.sendToPlayer(serverPlayer,
						new StatMessage(key, value, PlayerStats.getName(level, key).orElse("")));
			}
		});
	}

	@Override
	public CompoundTag serializeNBT(HolderLookup.Provider provider) {
		var tag = new CompoundTag();
		tag.put("stats", MAP_CODEC.encodeStart(NbtOps.INSTANCE, stats).getOrThrow());
		return tag;
	}

	@Override
	public void deserializeNBT(HolderLookup.Provider provider, CompoundTag nbt) {
		stats = MAP_CODEC.parse(NbtOps.INSTANCE, nbt.get("stats")).getOrThrow();
	}
}
