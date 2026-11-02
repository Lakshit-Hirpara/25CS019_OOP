import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.List;

public class LogAnalyser {
    public static void main(String[] args) throws Exception {
        Path directory = Files.createTempDirectory("oop-logs-");
        String keyword = "ERROR";
        int totalLines = 0;
        int matchingLines = 0;
        try {
            Files.write(directory.resolve("app-one.log"),
                    List.of("INFO started", "ERROR disk", "INFO stopped"), StandardCharsets.UTF_8);
            Files.write(directory.resolve("app-two.log"),
                    List.of("WARN slow", "ERROR network"), StandardCharsets.UTF_8);
            try (var paths = Files.newDirectoryStream(directory, "*.log")) {
                for (Path path : paths) {
                    int fileLines = 0;
                    int fileMatches = 0;
                    try (var reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
                        String line;
                        while ((line = reader.readLine()) != null) {
                            fileLines++;
                            if (line.contains(keyword)) {
                                fileMatches++;
                            }
                        }
                    }
                    BasicFileAttributes attributes = Files.readAttributes(path, BasicFileAttributes.class);
                    System.out.println(path.getFileName() + " | lines=" + fileLines
                            + " | matches=" + fileMatches + " | bytes=" + attributes.size());
                    totalLines += fileLines;
                    matchingLines += fileMatches;
                }
            }
            System.out.println("Total lines: " + totalLines);
            System.out.println("Lines containing " + keyword + ": " + matchingLines);
        } finally {
            try (var paths = Files.newDirectoryStream(directory)) {
                for (Path path : paths) {
                    Files.deleteIfExists(path);
                }
            }
            Files.deleteIfExists(directory);
        }
    }
}