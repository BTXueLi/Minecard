package mod.vemerion.minecard.helper;

import com.mojang.blaze3d.vertex.PoseStack;

import org.joml.Quaternionf;

import mod.vemerion.minecard.Main;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

public class Helper {
	public static String chat(String suffix) {
		return "chat." + Main.MODID + "." + suffix;
	}

	public static String gui(String suffix) {
		return "gui." + Main.MODID + "." + suffix;
	}

	public static String tutorial(int index) {
		return gui("tutorial" + index);
	}

	/** Builds a rotation from Euler angles in degrees, matching the old Mojang Quaternion constructor. */
	public static Quaternionf quat(float x, float y, float z) {
		return new Quaternionf().rotationXYZ((float) Math.toRadians(x), (float) Math.toRadians(y),
				(float) Math.toRadians(z));
	}

	/** Compatibility wrapper for the 1.21 ItemRenderer#renderStatic signature. */
	public static void renderStatic(ItemRenderer renderer, ItemStack stack, ItemDisplayContext context, int light,
			int overlay, PoseStack pose, MultiBufferSource buffer, int seed) {
		renderer.renderStatic(stack, context, light, overlay, pose, buffer, null, seed);
	}

	/** Renders text into a 3D scene, replacing the removed Font#draw methods. */
	public static int drawText(Font font, String text, float x, float y, int color, boolean shadow, PoseStack pose,
			MultiBufferSource buffer, int light) {
		return font.drawInBatch(text, x, y, color, shadow, pose.last().pose(), buffer, Font.DisplayMode.NORMAL, 0,
				light);
	}

	public static int drawText(Font font, Component text, float x, float y, int color, boolean shadow, PoseStack pose,
			MultiBufferSource buffer, int light) {
		return font.drawInBatch(text, x, y, color, shadow, pose.last().pose(), buffer, Font.DisplayMode.NORMAL, 0,
				light);
	}

	public static int drawText(Font font, FormattedCharSequence text, float x, float y, int color, boolean shadow,
			PoseStack pose, MultiBufferSource buffer, int light) {
		return font.drawInBatch(text, x, y, color, shadow, pose.last().pose(), buffer, Font.DisplayMode.NORMAL, 0,
				light);
	}
}
