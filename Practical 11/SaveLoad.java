import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Path;

public class SaveLoad {
    private static final class StudentRecord implements Serializable {
        private static final long serialVersionUID = 1L;

        private final String name;
        private final int score;
        private transient String sessionNote;

        StudentRecord(String name, int score, String sessionNote) {
            this.name = name;
            this.score = score;
            this.sessionNote = sessionNote;
        }
    }

    public static void main(String[] args) throws Exception {
        Path file = Files.createTempFile("oop-save-load-", ".dat");
        StudentRecord[] records = {
            new StudentRecord("Asha", 91, "active"),
            new StudentRecord("Dev", 84, "active")
        };
        try {
            try (ObjectOutputStream output = new ObjectOutputStream(Files.newOutputStream(file))) {
                output.writeObject(records);
            }
            StudentRecord[] loaded;
            try (ObjectInputStream input = new ObjectInputStream(Files.newInputStream(file))) {
                loaded = (StudentRecord[]) input.readObject();
            }
            for (StudentRecord record : loaded) {
                System.out.println(record.name + " | " + record.score + " | transient=" + record.sessionNote);
            }
        } finally {
            Files.deleteIfExists(file);
        }
    }
}