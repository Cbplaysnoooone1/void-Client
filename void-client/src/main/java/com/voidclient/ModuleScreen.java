package com.voidclient;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

/**
 * The Right Shift menu: one button per module to switch it on or off.
 */
public class ModuleScreen extends Screen {
	private static final int BUTTON_WIDTH = 160;
	private static final int BUTTON_HEIGHT = 20;
	private static final int SPACING = 24;

	public ModuleScreen() {
		super(Text.literal("Void Client"));
	}

	@Override
	protected void init() {
		int x = (this.width - BUTTON_WIDTH) / 2;
		int y = 50;

		for (Module module : Module.values()) {
			addDrawableChild(ButtonWidget.builder(label(module), button -> {
				module.toggle();
				button.setMessage(label(module));
				Config.save();
			}).dimensions(x, y, BUTTON_WIDTH, BUTTON_HEIGHT).build());
			y += SPACING;
		}

		addDrawableChild(ButtonWidget.builder(Text.literal("Done"), button -> close())
				.dimensions(x, y + 8, BUTTON_WIDTH, BUTTON_HEIGHT).build());
	}

	private static Text label(Module module) {
		return Text.literal(module.displayName + ": " + (module.enabled ? "ON" : "OFF"));
	}

	@Override
	public void render(DrawContext context, int mouseX, int mouseY, float delta) {
		super.render(context, mouseX, mouseY, delta);
		context.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, 24, 0xFFB388FF);
	}
}
