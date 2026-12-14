package dev.maciej.client.setting;

public class EnumSetting<E extends Enum<E>> extends Setting<E> {
	private final E[] values;

	public EnumSetting(String name, E defaultValue) {
		super(name, defaultValue);
		this.values = defaultValue.getDeclaringClass().getEnumConstants();
	}

	public void cycle() {
		value = values[(value.ordinal() + 1) % values.length];
	}
}
