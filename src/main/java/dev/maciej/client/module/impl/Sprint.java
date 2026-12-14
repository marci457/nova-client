package dev.maciej.client.module.impl;

import dev.maciej.client.module.Category;
import dev.maciej.client.module.Module;
import dev.maciej.client.setting.BoolSetting;

public class Sprint extends Module {
	private final BoolSetting onlyForward = add(new BoolSetting("Tylko do przodu", true));

	public Sprint() {
		super("Sprint", "Automatyczny sprint.", Category.MOVEMENT);
	}

	@Override
	public void onTick() {
		boolean moving = onlyForward.get()
				? mc.options.forwardKey.isPressed()
				: mc.options.forwardKey.isPressed() || mc.options.backKey.isPressed()
				|| mc.options.leftKey.isPressed() || mc.options.rightKey.isPressed();

		if (moving && !mc.player.isSneaking()) {
			mc.player.setSprinting(true);
		}
	}
}
