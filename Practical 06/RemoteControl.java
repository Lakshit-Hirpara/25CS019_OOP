public class RemoteControl {
    private interface Switchable {
        void on();
        void off();

        default void toggle() {
            off();
            on();
        }
    }

    private interface DevicePolicy {
        boolean maySwitchOn(Switchable device, int hour);
    }

    private static final class Fan implements Switchable {
        @Override
        public void on() {
            System.out.println("Fan on");
        }

        @Override
        public void off() {
            System.out.println("Fan off");
        }
    }

    private static final class Light implements Switchable {
        @Override
        public void on() {
            System.out.println("Light on");
        }

        @Override
        public void off() {
            System.out.println("Light off");
        }
    }

    public static void main(String[] args) {
        Switchable[] devices = {new Fan(), new Light()};
        for (Switchable device : devices) {
            device.toggle();
        }
        DevicePolicy quietHours = new DevicePolicy() {
            @Override
            public boolean maySwitchOn(Switchable device, int hour) {
                return hour >= 7 && hour < 23;
            }
        };
        DevicePolicy daytime = (device, hour) -> hour >= 8 && hour < 20;
        System.out.println("Anonymous policy: " + quietHours.maySwitchOn(devices[0], 21));
        System.out.println("Lambda policy: " + daytime.maySwitchOn(devices[1], 21));
    }
}