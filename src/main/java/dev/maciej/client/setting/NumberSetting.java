package dev.maciej.client.setting;

public class NumberSetting extends Setting<Double> {
	private final double min;
	private final double max;
	private final double step;

	public NumberSetting(String name, double defaultValue, double min, double max, double step) {
		super(name, defaultValue);
		this.min = min;
		this.max = max;
		this.step = step;
	}

	@Override
	public void set(Double v) {
		double clamped = Math.max(min, Math.min(max, v));
		this.value = Math.round(clamped / step) * step;
	}

	public double getMin() { return min; }
	public double getMax() { return max; }
	public int intValue() { return (int) Math.round(value); }
	public float floatValue() { return value.floatValue(); }

	public double fraction() { return (value - min) / (max - min); }

	public void setFraction(double f) {
		f = Math.max(0.0, Math.min(1.0, f));
		set(min + f * (max - min));
	}
}
