package dev.maciej.client;

import dev.maciej.client.gui.ClickGuiScreen;
import dev.maciej.client.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class MaciejClient implements ClientModInitializer {
	public static final String NAME = "MaciejClient";
	private static KeyBinding openGui;

	@Override
	public void onInitializeClient() {
		ModuleManager.init();

		openGui = KeyBindingHelper.registerKeyBinding(new KeyBinding(
				"key.maciejclient.gui",
				InputUtil.Type.KEYSYM,
				GLFW.GLFW_KEY_RIGHT_SHIFT,
				"category.maciejclient"));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (openGui.wasPressed()) {
				client.setScreen(new ClickGuiScreen());
			}
			ModuleManager.tick(client);
		});
	}
}
