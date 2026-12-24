public class DeviceNotFoundException extends Exception {
    public DeviceNotFoundException(int id) {
        super("Device with id " + id + " does not exist");
    }
}
