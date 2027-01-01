package mod.vemerion.minecard.init;

import mod.vemerion.minecard.Main;
import mod.vemerion.minecard.blockentity.GameBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.neoforge.registries.DeferredHolder;

public class ModBlockEntities {
	public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister
			.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, Main.MODID);

	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<GameBlockEntity>> GAME = BLOCK_ENTITIES.register("game",
			() -> BlockEntityType.Builder.<GameBlockEntity>of(GameBlockEntity::new, ModBlocks.GAME.get()).build(null));
}
