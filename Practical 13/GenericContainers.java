public class GenericContainers {
    private static final class Box<T> {
        private T value;

        Box(T value) {
            this.value = value;
        }

        T get() {
            return value;
        }

        void set(T value) {
            this.value = value;
        }
    }

    private record Pair<A, B>(A first, B second) {}

    private static <T> T first(T[] values) {
        if (values.length == 0) {
            throw new IllegalArgumentException("Array must not be empty.");
        }
        return values[0];
    }

    public static void main(String[] args) {
        Box<String> name = new Box<>("Asha");
        Box<Integer> score = new Box<>(95);
        Pair<String, Integer> student = new Pair<>(name.get(), score.get());
        System.out.println(student.first() + " scored " + student.second());
        System.out.println("First name: " + first(new String[] {"Dev", "Ira"}));
    }
}