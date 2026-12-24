public class DeviceAlreadyOnException extends Exception {
    public DeviceAlreadyOnException(SmartDevice device) {
        super("Device '" + device.getName() + "' (id " + device.getId() + ") is already on");
    }
}
