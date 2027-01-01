package mod.vemerion.minecard.screen.animation;

import mod.vemerion.minecard.game.CardProperty;
import mod.vemerion.minecard.screen.ClientCard;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource.BufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec2;

public class BurnAnimation extends Animation {

	private static final ResourceLocation TEXTURE = ResourceLocation.parse("textures/block/fire_1.png");
	private static final int WIDTH = ClientCard.CARD_WIDTH;
	private static final int HEIGHT = ClientCard.CARD_HEIGHT;
	private static final float Z = 0.1f;
	private static final int DISCARD_DURATION = 10;
	private static final int TEX_SIZE = 16;
	private static final int FRAMES = 512 / TEX_SIZE;

	private ClientCard card;
	private int timer;
	private int discardTimer;

	public BurnAnimation(Minecraft mc, ClientCard card, Runnable onDone) {
		super(mc, onDone);
		this.card = card;
	}

	@Override
	public boolean isDone() {
		return discardTimer > DISCARD_DURATION || card.isRemoved();
	}

	@Override
	public void render(int mouseX, int mouseY, BufferSource source, float partialTick) {
		var bufferbuilder = source.getBuffer(RenderType.text(TEXTURE));

		var pos = new Vec2(card.getPosition().x, card.getPosition().y);
		float discardProgress = discardTimer == 0 ? 0
				: Mth.clampedLerp(0, 1, (discardTimer + partialTick) / DISCARD_DURATION);
		float alpha = 0.5f;

		float index = timer % FRAMES;

		bufferbuilder.addVertex(pos.x, pos.y + HEIGHT * (1 - discardProgress), Z).setColor(1, 1, 1, alpha)
				.setUv(0, (index + (1 - discardProgress)) / FRAMES).setLight(LightTexture.FULL_BRIGHT);
		bufferbuilder.addVertex(pos.x + WIDTH, pos.y + HEIGHT * (1 - discardProgress), Z).setColor(1, 1, 1, alpha)
				.setUv(1, (index + (1 - discardProgress)) / FRAMES).setLight(LightTexture.FULL_BRIGHT);
		bufferbuilder.addVertex(pos.x + WIDTH, pos.y, Z).setColor(1, 1, 1, alpha).setUv(1, index / FRAMES)
				.setLight(LightTexture.FULL_BRIGHT);
		bufferbuilder.addVertex(pos.x, pos.y, Z).setColor(1, 1, 1, alpha).setUv(0, index / FRAMES).setLight(LightTexture.FULL_BRIGHT)
				;
	}

	@Override
	public void tick() {
		timer++;
		if (!card.hasProperty(CardProperty.BURN))
			discardTimer++;
	}

}
