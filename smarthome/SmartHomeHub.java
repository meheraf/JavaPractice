import java.util.ArrayList;
import java.util.List;

public class SmartHomeHub {
    private final List<SmartDevice> devices = new ArrayList<>();

    public void addDevice(SmartDevice device) {
        if (devices.stream().anyMatch(d -> d.getId() == device.getId())) {
            throw new IllegalArgumentException("Duplicate device id: " + device.getId());
        }
        devices.add(device);
    }

    public SmartDevice findDevice(int id) throws DeviceNotFoundException {
        return devices.stream()
                .filter(d -> d.getId() == id)
                .findFirst()
                .orElseThrow(() -> new DeviceNotFoundException(id));
    }

    public void turnOnDevice(int id) throws DeviceNotFoundException, DeviceAlreadyOnException {
        SmartDevice device = findDevice(id);
        if (device.isOn()) {
            throw new DeviceAlreadyOnException(device);
        }
        device.setOn(true);
    }

    public void turnOffDevice(int id) throws DeviceNotFoundException {
        findDevice(id).setOn(false);
    }

    /** Read-only copy, so callers cannot modify the internal list. */
    public List<SmartDevice> getDevices() {
        return List.copyOf(devices);
    }

    public List<SmartLight> findBrightActiveLights(int minBrightness) {
        return devices.stream()
                .filter(SmartLight.class::isInstance)
                .map(SmartLight.class::cast)
                .filter(light -> light.isOn() && light.getBrightness() > minBrightness)
                .toList();
    }

    public List<SmartThermostat> findThermostatsAbove(double minTemperature) {
        return devices.stream()
                .filter(SmartThermostat.class::isInstance)
                .map(SmartThermostat.class::cast)
                .filter(t -> t.getTemperature() > minTemperature)
                .toList();
    }
}
