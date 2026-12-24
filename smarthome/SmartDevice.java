public abstract class SmartDevice {
    private final int id;
    private String name;
    private boolean isOn;

    protected SmartDevice(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public boolean isOn() { return isOn; }
    public void setOn(boolean on) { this.isOn = on; }

    @Override
    public String toString() {
        return "id=" + id + ", name='" + name + "', state=" + (isOn ? "ON" : "OFF");
    }
}
