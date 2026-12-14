package dev.maciej.client.gui;

import dev.maciej.client.module.Category;
import dev.maciej.client.module.Module;
import dev.maciej.client.module.ModuleManager;
import dev.maciej.client.setting.BoolSetting;
import dev.maciej.client.setting.EnumSetting;
import dev.maciej.client.setting.NumberSetting;
import dev.maciej.client.setting.Setting;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class ClickGuiScreen extends Screen {
	private static final int W = 660;
	private static final int H = 380;
	private static final int SET_W = 318;

	private static final int BG = 0xF0161A23;
	private static final int HEADER = 0xFF0D1018;
	private static final int PANEL = 0xFF1D2232;
	private static final int ACCENT = 0xFF7C5CFF;
	private static final int OFF = 0xFF2A3040;
	private static final int TEXT = 0xFFE8EAF2;
	private static final int MUTED = 0xFF8A92A8;

	private Category category = Category.COMBAT;
	private Module selected;
	private NumberSetting dragging;
	private int left;
	private int top;

	public ClickGuiScreen() {
		super(Text.literal("MaciejClient"));
	}

	@Override
	protected void init() {
		left = (width - W) / 2;
		top = (height - H) / 2;
	}

	@Override
	public boolean shouldPause() { return false; }

	@Override
	public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
		super.render(ctx, mouseX, mouseY, delta);

		ctx.fill(left, top, left + W, top + H, BG);
		ctx.fill(left, top, left + W, top + 28, HEADER);
		ctx.drawTextWithShadow(textRenderer, "MaciejClient", left + 12, top + 10, ACCENT);

		// kategorie
		int y = top + 38;
		for (Category c : Category.values()) {
			boolean active = c == category;
			if (active) ctx.fill(left + 8, y, left + 118, y + 20, PANEL);
			ctx.drawTextWithShadow(textRenderer, c.display(), left + 16, y + 6, active ? TEXT : MUTED);
			y += 24;
		}

		// moduly
		y = top + 38;
		for (Module m : ModuleManager.byCategory(category)) {
			int x0 = left + 128;
			int x1 = left + 318;
			if (m == selected) ctx.fill(x0, y, x1, y + 22, PANEL);
			ctx.drawTextWithShadow(textRenderer, m.getName(), x0 + 8, y + 7, TEXT);
			drawToggle(ctx, x1 - 34, y + 5, m.isEnabled());
			y += 26;
		}

		// ustawienia wybranego modulu
		if (selected != null) {
			int sx = left + 330;
			ctx.drawTextWithShadow(textRenderer, selected.getName(), sx, top + 38, ACCENT);
			int i = 0;
			for (Setting<?> s : selected.getSettings()) {
				int sy = top + 56 + i * 30;
				ctx.drawTextWithShadow(textRenderer, s.getName(), sx, sy, TEXT);
				if (s instanceof BoolSetting b) {
					drawToggle(ctx, sx + SET_W - 26, sy - 2, b.get());
				} else if (s instanceof NumberSetting n) {
					String v = String.format("%.1f", n.get());
					ctx.drawTextWithShadow(textRenderer, v, sx + SET_W - textRenderer.getWidth(v), sy, ACCENT);
					ctx.fill(sx, sy + 13, sx + SET_W, sy + 16, OFF);
					ctx.fill(sx, sy + 13, sx + (int) (SET_W * n.fraction()), sy + 16, ACCENT);
				} else if (s instanceof EnumSetting<?> e) {
					String v = String.valueOf(e.get());
					ctx.drawTextWithShadow(textRenderer, v, sx + SET_W - textRenderer.getWidth(v), sy, ACCENT);
				}
				i++;
			}
		}
	}

	private void drawToggle(DrawContext ctx, int x, int y, boolean on) {
		ctx.fill(x, y, x + 26, y + 12, on ? ACCENT : OFF);
		int kx = on ? x + 15 : x + 1;
		ctx.fill(kx, y + 1, kx + 10, y + 11, on ? 0xFFFFFFFF : MUTED);
	}

	private static boolean hit(double mx, double my, int x, int y, int w, int h) {
		return mx >= x && mx < x + w && my >= y && my < y + h;
	}

	@Override
	public boolean mouseClicked(double mx, double my, int button) {
		int y = top + 38;
		for (Category c : Category.values()) {
			if (hit(mx, my, left + 8, y, 110, 20)) {
				category = c;
				selected = null;
				return true;
			}
			y += 24;
		}

		y = top + 38;
		for (Module m : ModuleManager.byCategory(category)) {
			if (hit(mx, my, left + 128, y, 190, 22)) {
				if (mx >= left + 318 - 34) m.toggle(); else selected = m;
				return true;
			}
			y += 26;
		}

		if (selected != null) {
			int i = 0;
			for (Setting<?> s : selected.getSettings()) {
				int sy = top + 56 + i * 30;
				if (hit(mx, my, left + 330, sy - 3, SET_W, 28)) {
					if (s instanceof BoolSetting b) b.toggle();
					else if (s instanceof EnumSetting<?> e) e.cycle();
					else if (s instanceof NumberSetting n) {
						dragging = n;
						updateSlider(mx);
					}
					return true;
				}
				i++;
			}
		}
		return super.mouseClicked(mx, my, button);
	}

	@Override
	public boolean mouseDragged(double mx, double my, int button, double dx, double dy) {
		if (dragging != null) {
			updateSlider(mx);
			return true;
		}
		return super.mouseDragged(mx, my, button, dx, dy);
	}

	@Override
	public boolean mouseReleased(double mx, double my, int button) {
		dragging = null;
		return super.mouseReleased(mx, my, button);
	}

	private void updateSlider(double mx) {
		dragging.setFraction((mx - (left + 330)) / SET_W);
	}
}
