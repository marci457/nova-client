package dev.maciej.client.module.impl;

import dev.maciej.client.module.Category;
import dev.maciej.client.module.Module;
import dev.maciej.client.setting.BoolSetting;
import dev.maciej.client.setting.EnumSetting;
import dev.maciej.client.setting.NumberSetting;
import net.minecraft.text.Text;

/**
 * SCHEMAT MODULU - skopiuj ten plik, zmien nazwe klasy, nazwe w super(...),
 * ustawienia i logike w onTick(), potem dodaj linijke w ModuleManager.init().
 */
public class ExampleModule extends Module {

	// 1) USTAWIENIA - kazde add(...) pojawia sie automatycznie w GUI
	private final BoolSetting onlyWhenSneaking = add(new BoolSetting("Tylko na sneaku", false));
	private final NumberSetting delayTicks = add(new NumberSetting("Opóźnienie (ticki)", 20, 0, 100, 1));
	private final NumberSetting range = add(new NumberSetting("Zasięg", 4.5, 1.0, 6.0, 0.1));
	private final EnumSetting<Mode> mode = add(new EnumSetting<>("Tryb", Mode.PIERWSZY));

	public enum Mode { PIERWSZY, DRUGI, TRZECI }

	private int timer;

	// 2) NAZWA, OPIS, KATEGORIA
	public ExampleModule() {
		super("Example", "Szablon modulu do kopiowania.", Category.MISC);
		// setKey(GLFW.GLFW_KEY_G); // opcjonalny skrot klawiszowy
	}

	// 3) CO SIE DZIEJE PRZY WLACZENIU / WYLACZENIU
	@Override
	protected void onEnable() {
		timer = 0;
		mc.player.sendMessage(Text.literal("Example: włączony"), false);
	}

	@Override
	protected void onDisable() {
		if (mc.player != null) mc.player.sendMessage(Text.literal("Example: wyłączony"), false);
	}

	// 4) LOGIKA - wywolywana co tick (20 razy na sekunde)
	@Override
	public void onTick() {
		if (onlyWhenSneaking.get() && !mc.player.isSneaking()) return;

		if (timer > 0) {
			timer--;
			return;
		}
		timer = delayTicks.intValue();

		// tu wstaw wlasna akcje, np. uzyj range.get() i mode.get()
		mc.player.sendMessage(Text.literal("Example tick | tryb: " + mode.get()
				+ " | zasięg: " + range.get()), true);
	}
}
