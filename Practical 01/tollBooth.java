import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class TollBooth {
    private record Vehicle(String number, String type) {}

    public static void main(String[] args) {
        int totalToll = 0;
        Map<String, Integer> counts = new HashMap<>();
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                String number = scanner.nextLine().trim();
                if (number.equalsIgnoreCase("done")) {
                    break;
                }
                String type = scanner.nextLine().trim().toLowerCase();
                Vehicle vehicle = new Vehicle(number, type);
                int toll = switch (vehicle.type()) {
                    case "bike" -> 20;
                    case "car" -> 50;
                    case "truck" -> 150;
                    default -> -1;
                };
                if (toll < 0) {
                    System.out.println("Invalid vehicle type.");
                    continue;
                }
                totalToll += toll;
                counts.merge(vehicle.type(), 1, Integer::sum);
            }
        }
        int highestCount = counts.values().stream().mapToInt(Integer::intValue).max().orElse(0);
        String mostFrequent = counts.entrySet().stream()
                .filter(entry -> entry.getValue() == highestCount)
                .map(Map.Entry::getKey)
                .sorted()
                .reduce((first, second) -> "tie")
                .orElse("none");
        System.out.println("Total toll: " + totalToll);
        System.out.println("Most frequent: " + mostFrequent);
    }
}