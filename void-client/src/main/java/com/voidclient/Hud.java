package com.voidclient;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;

/**
 * Draws all of Void Client's on-screen modules.
 */
public class Hud implements HudElement {
	private static final int WHITE = 0xFFFFFFFF;
	private static final int PURPLE = 0xFFB388FF;
	private static final int KEY_IDLE = 0x66000000;
	private static final int KEY_DOWN = 0xBBFFFFFF;

	private static final EquipmentSlot[] ARMOR_SLOTS = {
			EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET
	};

	@Override
	public void render(DrawContext context, RenderTickCounter tickCounter) {
		MinecraftClient client = MinecraftClient.getInstance();
		if (client.player == null || client.options.hudHidden) {
			return;
		}

		TextRenderer font = client.textRenderer;
		int y = 6;

		if (Module.FPS.enabled) {
			context.drawText(font, "FPS: " + client.getCurrentFps(), 6, y, WHITE, true);
			y += 11;
		}

		if (Module.COORDS.enabled) {
			String coords = String.format("XYZ: %.1f / %.1f / %.1f",
					client.player.getX(), client.player.getY(), client.player.getZ());
			context.drawText(font, coords, 6, y, WHITE, true);
			y += 11;
		}

		if (Module.ARMOR.enabled) {
			drawArmor(context, client, font, y);
		}

		if (Module.KEYSTROKES.enabled) {
			drawKeystrokes(context, client, font);
		}

		// Small watermark so you know the client is running.
		String mark = "Void Client";
		context.drawText(font, mark, context.getScaledWindowWidth() - font.getWidth(mark) - 6, 6, PURPLE, true);
	}

	private void drawArmor(DrawContext context, MinecraftClient client, TextRenderer font, int startY) {
		int y = startY + 2;
		for (EquipmentSlot slot : ARMOR_SLOTS) {
			ItemStack stack = client.player.getEquippedStack(slot);
			if (stack.isEmpty()) {
				continue;
			}

			context.drawItem(stack, 6, y);

			if (stack.isDamageable()) {
				int max = stack.getMaxDamage();
				int left = max - stack.getDamage();
				int percent = Math.round(100f * left / max);
				int color = percent > 50 ? 0xFF55FF55 : percent > 25 ? 0xFFFFFF55 : 0xFFFF5555;
				context.drawText(font, left + "/" + max, 26, y + 4, color, true);
			}
			y += 18;
		}
	}

	private void drawKeystrokes(DrawContext context, MinecraftClient client, TextRenderer font) {
		int size = 20;
		int gap = 2;
		int x = 8;
		int y = context.getScaledWindowHeight() - 90;

		drawKey(context, font, "W", client.options.forwardKey, x + size + gap, y, size, size);
		drawKey(context, font, "A", client.options.leftKey, x, y + size + gap, size, size);
		drawKey(context, font, "S", client.options.backKey, x + size + gap, y + size + gap, size, size);
		drawKey(context, font, "D", client.options.rightKey, x + 2 * (size + gap), y + size + gap, size, size);

		int row3 = y + 2 * (size + gap);
		int half = (3 * size + 2 * gap - gap) / 2;
		drawKey(context, font, "LMB", client.options.attackKey, x, row3, half, size);
		drawKey(context, font, "RMB", client.options.useKey, x + half + gap, row3, half, size);

		int row4 = row3 + size + gap;
		drawKey(context, font, "SPACE", client.options.jumpKey, x, row4, 3 * size + 2 * gap, size / 2 + 4);
	}

	private void drawKey(DrawContext context, TextRenderer font, String label, KeyBinding key,
						 int x, int y, int w, int h) {
		boolean down = key.isPressed();
		context.fill(x, y, x + w, y + h, down ? KEY_DOWN : KEY_IDLE);

		int textColor = down ? 0xFF000000 : WHITE;
		int textX = x + (w - font.getWidth(label)) / 2;
		int textY = y + (h - 8) / 2;
		context.drawText(font, label, textX, textY, textColor, false);
	}
}
