import java.io.Serializable;

public record Customer(String customerId, String name, String email, String mobile) implements Serializable {
    private static final long serialVersionUID = 1L;
    private static long nextId = 100;

    public Customer {
        if (name == null || name.isBlank() || email == null || email.isBlank()
                || mobile == null || mobile.isBlank()) {
            throw new IllegalArgumentException("Name, email, and mobile are required.");
        }
    }

    public static synchronized Customer create(String name, String email, String mobile) {
        return new Customer("CUST" + ++nextId, name.trim(), email.trim(), mobile.trim());
    }

    static synchronized void updateSequence(String customerId) {
        try {
            nextId = Math.max(nextId, Long.parseLong(customerId.substring(4)));
        } catch (NumberFormatException | IndexOutOfBoundsException ignored) {
        }
    }
}