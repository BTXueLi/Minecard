package mod.vemerion.minecard.init;

import mod.vemerion.minecard.Main;
import mod.vemerion.minecard.entity.CardGameRobot;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.EventBusSubscriber.Bus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.neoforge.registries.DeferredHolder;

@EventBusSubscriber(bus = Bus.MOD, modid = Main.MODID)
public class ModEntities {
	public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE,
			Main.MODID);

	public static final DeferredHolder<EntityType<?>, EntityType<CardGameRobot>> CARD_GAME_ROBOT = ENTITIES.register("card_game_robot",
			() -> EntityType.Builder.<CardGameRobot>of(CardGameRobot::new, MobCategory.MISC).sized(1f, 2.3f).build(""));

	@SubscribeEvent
	public static void onRegisterEntityAttributes(EntityAttributeCreationEvent event) {
		event.put(CARD_GAME_ROBOT.get(), CardGameRobot.attributes().build());
	}
}
