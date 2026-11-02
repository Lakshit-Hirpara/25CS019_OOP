import java.util.List;
import java.util.Map;

public class StockIssue {
    private static final class InvalidQuantityException extends Exception {
        InvalidQuantityException() {
            super("Quantity must be greater than zero.");
        }
    }

    private static final class OutOfStockException extends Exception {
        private final int shortfall;

        OutOfStockException(int shortfall) {
            super("Insufficient stock; shortfall: " + shortfall);
            this.shortfall = shortfall;
        }

        int getShortfall() {
            return shortfall;
        }
    }

    private record Request(String item, int quantity) {}

    private static final class Warehouse {
        private final Map<String, Integer> stock = new java.util.HashMap<>(Map.of("bolt", 12, "nut", 5));

        void issue(String item, int quantity) throws InvalidQuantityException, OutOfStockException {
            if (quantity <= 0) {
                throw new InvalidQuantityException();
            }
            int available = stock.getOrDefault(item, 0);
            if (quantity > available) {
                throw new OutOfStockException(quantity - available);
            }
            stock.put(item, available - quantity);
        }
    }

    public static void main(String[] args) {
        Warehouse warehouse = new Warehouse();
        List<Request> requests = List.of(
                new Request("bolt", 4),
                new Request("nut", 8),
                new Request("bolt", 0),
                new Request("washer", 2));
        for (Request request : requests) {
            try {
                warehouse.issue(request.item(), request.quantity());
                System.out.println("Issued " + request.quantity() + " " + request.item());
            } catch (OutOfStockException exception) {
                System.out.println(exception.getMessage());
            } catch (InvalidQuantityException exception) {
                System.out.println(exception.getMessage());
            }
        }
    }
}