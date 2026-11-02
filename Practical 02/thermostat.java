class Thermostat {
    private static final int MIN = 16;
    private static final int MAX = 30;
    private static int activeCount;

    private final String location;
    private int temperature;

    public Thermostat(String location, int startTemp) {
        this.location = location;
        temperature = startTemp >= MIN && startTemp <= MAX ? startTemp : 22;
        activeCount++;
    }

    public Thermostat(String location) {
        this(location, 22);
    }

    public void raise() {
        if (temperature < MAX) {
            temperature++;
        } else {
            System.out.println("Already at maximum (30)");
        }
    }

    public void lower() {
        if (temperature > MIN) {
            temperature--;
        } else {
            System.out.println("Already at minimum (16)");
        }
    }

    public int getTemperature() {
        return temperature;
    }

    public static int getActiveCount() {
        return activeCount;
    }

    public static void main(String[] args) {
        Thermostat livingRoom = new Thermostat("Living room", 25);
        Thermostat bedroom = new Thermostat("Bedroom");
        System.out.println(bedroom.location + ": " + bedroom.getTemperature());
        for (int count = 0; count < 10; count++) {
            livingRoom.raise();
            System.out.println(livingRoom.getTemperature());
        }
        for (int count = 0; count < 20; count++) {
            livingRoom.lower();
            System.out.println(livingRoom.getTemperature());
        }
        System.out.println("Active thermostats: " + getActiveCount());
    }
}