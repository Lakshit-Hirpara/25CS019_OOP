import java.util.Scanner;

public class ChatFilter {
    public static void main(String[] args) {
        String[] logs = {
            "10:05 alice Hello there",
            "10:06 bob Good morning",
            "BROKEN"
        };
        StringBuilder report = new StringBuilder();
        int matches = 0;

        try (Scanner scanner = new Scanner(System.in)) {
            String keyword = scanner.nextLine().trim().toLowerCase();
            for (String line : logs) {
                String[] parts = line.split(" ", 3);
                if (parts.length < 3) {
                    continue;
                }
                if (parts[2].toLowerCase().contains(keyword)) {
                    matches++;
                    report.append(parts[0]).append(' ').append(parts[1]).append(": ")
                            .append(parts[2]).append(System.lineSeparator());
                }
            }
        }
        System.out.println("Matches: " + matches);
        System.out.print(report);
    }
}