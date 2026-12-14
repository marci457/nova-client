package dev.maciej.client.module;

import dev.maciej.client.setting.Setting;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.List;

public abstract class Module {
	protected static final MinecraftClient mc = MinecraftClient.getInstance();

	private final String name;
	private final String description;
	private final Category category;
	private final List<Setting<?>> settings = new ArrayList<>();
	private boolean enabled;
	private int key = GLFW.GLFW_KEY_UNKNOWN;

	protected Module(String name, String description, Category category) {
		this.name = name;
		this.description = description;
		this.category = category;
	}

	/** Rejestruje ustawienie, zeby pojawilo sie w GUI. */
	protected <S extends Setting<?>> S add(S setting) {
		settings.add(setting);
		return setting;
	}

	public void toggle() { setEnabled(!enabled); }

	public void setEnabled(boolean enabled) {
		if (this.enabled == enabled) return;
		this.enabled = enabled;
		if (enabled) onEnable(); else onDisable();
	}

	/** Wywolywane raz po wlaczeniu. */
	protected void onEnable() {}
	/** Wywolywane raz po wylaczeniu. */
	protected void onDisable() {}
	/** Wywolywane co tick (20x/s), tylko gdy modul jest wlaczony i jestes w swiecie. */
	public void onTick() {}

	public String getName() { return name; }
	public String getDescription() { return description; }
	public Category getCategory() { return category; }
	public List<Setting<?>> getSettings() { return settings; }
	public boolean isEnabled() { return enabled; }
	public int getKey() { return key; }
	public void setKey(int key) { this.key = key; }
}
