public class SmartThermostat extends SmartDevice {
    private double temperature;

    public SmartThermostat(int id, String name, double temperature) {
        super(id, name);
        this.temperature = temperature;
    }

    public double getTemperature() { return temperature; }
    public void setTemperature(double temperature) { this.temperature = temperature; }

    @Override
    public String toString() {
        return "SmartThermostat{" + super.toString() + ", temperature=" + temperature + "°C}";
    }
}
