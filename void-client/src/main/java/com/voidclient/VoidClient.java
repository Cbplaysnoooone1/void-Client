package com.voidclient;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class VoidClient implements ClientModInitializer {
	public static final String MOD_ID = "voidclient";
	public static final Logger LOGGER = LoggerFactory.getLogger("Void Client");

	private static final int ZOOM_FOV = 30;

	private static KeyBinding menuKey;
	private static KeyBinding zoomKey;

	private static boolean zooming = false;
	private static int savedFov = 70;

	@Override
	public void onInitializeClient() {
		Config.load();

		KeyBinding.Category category = KeyBinding.Category.create(Identifier.of(MOD_ID, "main"));

		menuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
				"key.voidclient.menu", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, category));
		zoomKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
				"key.voidclient.zoom", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_C, category));

		HudElementRegistry.addLast(Identifier.of(MOD_ID, "hud"), new Hud());

		ClientTickEvents.END_CLIENT_TICK.register(this::onTick);

		LOGGER.info("Void Client loaded. Press Right Shift in-game to open the module menu.");
	}

	private void onTick(MinecraftClient client) {
		while (menuKey.wasPressed()) {
			if (client.currentScreen == null) {
				client.setScreen(new ModuleScreen());
			}
		}

		handleZoom(client);
		handleSprint(client);
	}

	private void handleZoom(MinecraftClient client) {
		boolean wantZoom = Module.ZOOM.enabled && client.currentScreen == null && zoomKey.isPressed();

		if (wantZoom && !zooming) {
			savedFov = client.options.getFov().getValue();
			zooming = true;
		}

		if (wantZoom) {
			client.options.getFov().setValue(ZOOM_FOV);
		} else if (zooming) {
			client.options.getFov().setValue(savedFov);
			zooming = false;
		}
	}

	private void handleSprint(MinecraftClient client) {
		if (!Module.TOGGLE_SPRINT.enabled || client.player == null || client.currentScreen != null) {
			return;
		}

		boolean movingForward = client.options.forwardKey.isPressed();
		boolean canSprint = !client.player.isSneaking()
				&& !client.player.isUsingItem()
				&& client.player.getHungerManager().getFoodLevel() > 6;

		if (movingForward && canSprint) {
			client.player.setSprinting(true);
		}
	}
}
