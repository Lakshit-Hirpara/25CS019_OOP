import java.util.Scanner;

class VendingMachine {
    private enum Coin {
        ONE,
        TWO,
        FIVE,
        TEN
    }

    public static void main(String[] args) {
        final int price = 15;
        int total = 0;
        try (Scanner scanner = new Scanner(System.in)) {
            while (total < price) {
                Coin coin;
                try {
                    coin = Coin.valueOf(scanner.nextLine().trim().toUpperCase());
                } catch (IllegalArgumentException exception) {
                    System.out.println("Invalid coin. Use ONE, TWO, FIVE, or TEN.");
                    continue;
                }
                total += switch (coin) {
                    case ONE -> 1;
                    case TWO -> 2;
                    case FIVE -> 5;
                    case TEN -> 10;
                };
                System.out.println("Total: " + total);
            }
        }
        System.out.println("Paid. Change: " + (total - price));
    }
}