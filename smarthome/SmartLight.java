public class SmartLight extends SmartDevice {
    private int brightness;

    public SmartLight(int id, String name, int brightness) {
        super(id, name);
        setBrightness(brightness);
    }

    public int getBrightness() { return brightness; }

    public void setBrightness(int brightness) {
        if (brightness < 0 || brightness > 100) {
            throw new IllegalArgumentException("Brightness must be 0-100, got " + brightness);
        }
        this.brightness = brightness;
    }

    @Override
    public String toString() {
        return "SmartLight{" + super.toString() + ", brightness=" + brightness + "%}";
    }
}
