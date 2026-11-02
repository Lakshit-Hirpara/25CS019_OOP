import java.util.ArrayList;
import java.util.List;

public class LayeredApp {
    private record Item(String name) {}

    private static final class Service {
        private final List<Item> items = new ArrayList<>();

        void add(String name) {
            if (name == null || name.isBlank()) {
                throw new IllegalArgumentException("Item name is required.");
            }
            items.add(new Item(name.trim()));
        }

        int count() {
            return items.size();
        }

        List<Item> getAll() {
            return List.copyOf(items);
        }
    }

    private static void testAddingIncreasesCount() {
        Service service = new Service();
        service.add("Notebook");
        if (service.count() != 1) {
            throw new AssertionError("Adding an item must increase the count.");
        }
    }

    private static void testInvalidItemThrows() {
        Service service = new Service();
        try {
            service.add(" ");
            throw new AssertionError("Blank names must be rejected.");
        } catch (IllegalArgumentException expected) {
            if (!expected.getMessage().contains("required")) {
                throw expected;
            }
        }
    }

    public static void main(String[] args) {
        Service service = new Service();
        service.add("Notebook");
        service.add("Pen");
        for (Item item : service.getAll()) {
            System.out.println(item.name());
        }
        testAddingIncreasesCount();
        testInvalidItemThrows();
        System.out.println("Tests passed: 2");
    }
}