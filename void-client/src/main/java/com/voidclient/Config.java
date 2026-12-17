package com.voidclient;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/**
 * Saves which modules are on/off to config/voidclient.properties.
 */
public final class Config {
	private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("voidclient.properties");

	private Config() {
	}

	public static void load() {
		if (!Files.exists(FILE)) {
			return;
		}
		Properties props = new Properties();
		try (Reader reader = Files.newBufferedReader(FILE)) {
			props.load(reader);
		} catch (IOException e) {
			VoidClient.LOGGER.warn("Could not read config", e);
			return;
		}
		for (Module module : Module.values()) {
			String value = props.getProperty(module.name());
			if (value != null) {
				module.enabled = Boolean.parseBoolean(value);
			}
		}
	}

	public static void save() {
		Properties props = new Properties();
		for (Module module : Module.values()) {
			props.setProperty(module.name(), Boolean.toString(module.enabled));
		}
		try (Writer writer = Files.newBufferedWriter(FILE)) {
			props.store(writer, "Void Client modules");
		} catch (IOException e) {
			VoidClient.LOGGER.warn("Could not save config", e);
		}
	}
}
