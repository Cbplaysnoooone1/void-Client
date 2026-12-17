package com.voidclient;

/**
 * Every toggleable feature of Void Client.
 */
public enum Module {
	FPS("FPS Counter"),
	COORDS("Coordinates"),
	ARMOR("Armor Durability"),
	KEYSTROKES("Keystrokes"),
	ZOOM("Zoom (hold C)"),
	TOGGLE_SPRINT("Toggle Sprint");

	public final String displayName;
	public boolean enabled = true;

	Module(String displayName) {
		this.displayName = displayName;
	}

	public void toggle() {
		enabled = !enabled;
	}
}
