package dev.maciej.client.module;

public enum Category {
	COMBAT("Walka"),
	MOVEMENT("Ruch"),
	PLAYER("Gracz"),
	WORLD("Świat"),
	RENDER("Wygląd"),
	MISC("Inne");

	private final String display;

	Category(String display) { this.display = display; }

	public String display() { return display; }
}
