import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;

public final class ReportGenerator {
    private ReportGenerator() {}

    public static String generate(Path logDirectory, Path reportFile) throws IOException {
        long deposits = 0;
        long withdrawals = 0;
        StringBuilder report = new StringBuilder();
        report.append("MiniBank end-of-day report").append(System.lineSeparator());

        if (Files.isDirectory(logDirectory)) {
            try (DirectoryStream<Path> paths = Files.newDirectoryStream(logDirectory, "*.log")) {
                for (Path path : paths) {
                    BasicFileAttributes attributes = Files.readAttributes(path, BasicFileAttributes.class);
                    if (attributes.size() == 0) {
                        continue;
                    }
                    report.append(path.getFileName()).append(" | size=").append(attributes.size())
                            .append(" | modified=").append(attributes.lastModifiedTime())
                            .append(System.lineSeparator());
                    try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
                        String line;
                        while ((line = reader.readLine()) != null) {
                            String[] fields = line.split("\\|", -1);
                            if (fields.length < 3) {
                                continue;
                            }
                            long amount;
                            try {
                                amount = Long.parseLong(fields[2]);
                            } catch (NumberFormatException exception) {
                                continue;
                            }
                            switch (fields[0]) {
                                case "DEPOSIT", "TRANSFER_IN" -> deposits += amount;
                                case "WITHDRAW", "TRANSFER_OUT" -> withdrawals += amount;
                                default -> { }
                            }
                        }
                    }
                }
            }
        }

        report.append("Total deposits: ").append(deposits).append(System.lineSeparator());
        report.append("Total withdrawals: ").append(withdrawals).append(System.lineSeparator());
        report.append("Net change: ").append(deposits - withdrawals).append(System.lineSeparator());
        Path parent = reportFile.toAbsolutePath().getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }
        Files.writeString(reportFile, report.toString(), StandardCharsets.UTF_8);
        return report.toString();
    }
}