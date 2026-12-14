package dev.maciej.client.module;

import dev.maciej.client.module.impl.ExampleModule;
import dev.maciej.client.module.impl.Sprint;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ModuleManager {
	private static final List<Module> MODULES = new ArrayList<>();
	private static final Map<Module, Boolean> WAS_DOWN = new HashMap<>();

	private ModuleManager() {}

	/** Tu rejestrujesz wszystkie moduly. */
	public static void init() {
		register(new Sprint());
		register(new ExampleModule());
	}

	public static void register(Module module) { MODULES.add(module); }

	public static List<Module> all() { return MODULES; }

	public static List<Module> byCategory(Category category) {
		return MODULES.stream().filter(m -> m.getCategory() == category).toList();
	}

	public static void tick(MinecraftClient mc) {
		if (mc.player == null || mc.world == null) return;
		handleKeybinds(mc);
		for (Module m : MODULES) {
			if (m.isEnabled()) m.onTick();
		}
	}

	private static void handleKeybinds(MinecraftClient mc) {
		if (mc.currentScreen != null) return;
		for (Module m : MODULES) {
			if (m.getKey() == GLFW.GLFW_KEY_UNKNOWN) continue;
			boolean down = InputUtil.isKeyPressed(mc.getWindow().getHandle(), m.getKey());
			boolean was = Boolean.TRUE.equals(WAS_DOWN.get(m));
			if (down && !was) m.toggle();
			WAS_DOWN.put(m, down);
		}
	}
}
