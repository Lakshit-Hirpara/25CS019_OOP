import java.util.Scanner;

public class GuardedCalculator {
    private static final class DivideByZeroException extends Exception {
        DivideByZeroException() {
            super("Division by zero is not allowed.");
        }
    }

    private static double calculate(double left, String operator, double right) throws DivideByZeroException {
        return switch (operator) {
            case "+" -> left + right;
            case "-" -> left - right;
            case "*" -> left * right;
            case "/" -> {
                if (right == 0) {
                    throw new DivideByZeroException();
                }
                yield left / right;
            }
            default -> throw new IllegalArgumentException("Use +, -, *, or /.");
        };
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            boolean complete = false;
            while (!complete) {
                boolean valid = false;
                try {
                    System.out.print("First number: ");
                    double left = Double.parseDouble(scanner.nextLine().trim());
                    System.out.print("Operator: ");
                    String operator = scanner.nextLine().trim();
                    System.out.print("Second number: ");
                    double right = Double.parseDouble(scanner.nextLine().trim());
                    System.out.println("Result: " + calculate(left, operator, right));
                    valid = true;
                    complete = true;
                } catch (NumberFormatException exception) {
                    System.out.println("Enter valid numbers.");
                } catch (DivideByZeroException | IllegalArgumentException exception) {
                    System.out.println(exception.getMessage());
                } finally {
                    System.out.println("Calculation attempt finished.");
                }
                if (!valid) {
                    System.out.println("Try the calculation again.");
                }
            }
        }
    }
}