public class Demo {
    public static void main(String[] args) {
        SmartHomeHub hub = new SmartHomeHub();

        hub.addDevice(new SmartLight(1, "Living Room Light", 80));
        hub.addDevice(new SmartLight(2, "Bedroom Light", 30));
        hub.addDevice(new SmartLight(3, "Kitchen Light", 100));
        hub.addDevice(new SmartThermostat(4, "Hall Thermostat", 23.5));
        hub.addDevice(new SmartThermostat(5, "Office Thermostat", 20.0));

        try {
            hub.turnOnDevice(1);
            hub.turnOnDevice(2);
            hub.turnOnDevice(3);
            hub.turnOnDevice(4);
            hub.turnOffDevice(3);
        } catch (DeviceNotFoundException | DeviceAlreadyOnException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            hub.turnOnDevice(1); // already on
        } catch (DeviceNotFoundException | DeviceAlreadyOnException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            hub.turnOnDevice(99); // does not exist
        } catch (DeviceNotFoundException | DeviceAlreadyOnException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\nAll devices:");
        hub.getDevices().forEach(System.out::println);

        System.out.println("\nLights that are on with brightness > 50:");
        hub.findBrightActiveLights(50).forEach(System.out::println);

        System.out.println("\nThermostats set above 22°C:");
        hub.findThermostatsAbove(22).forEach(System.out::println);
    }
}
