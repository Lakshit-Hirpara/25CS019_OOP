import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class MiniBank {
    private final AccountStore store = new AccountStore();
    private final Scanner scanner;
    private final Path dataDirectory = Path.of(System.getProperty("user.home"), ".oop-minibank");
    private final Path accountFile = dataDirectory.resolve("accounts.dat");
    private final Path logDirectory = dataDirectory.resolve("logs");
    private final Path transactionFile = logDirectory.resolve("transactions.log");
    private final Path reportFile = dataDirectory.resolve("daily-report.txt");

    private MiniBank(Scanner scanner) {
        this.scanner = scanner;
        loadAccounts();
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            new MiniBank(scanner).run();
        }
    }

    private void run() {
        boolean running = true;
        while (running) {
            printMenu();
            switch (readInteger("Choose: ")) {
                case 1 -> openAccount();
                case 2 -> deposit();
                case 3 -> withdraw();
                case 4 -> transfer();
                case 5 -> checkBalance();
                case 6 -> showHistory();
                case 7 -> listAccounts();
                case 8 -> generateReport();
                case 9 -> {
                    saveAccounts();
                    running = false;
                    System.out.println("Thank you for using MiniBank.");
                }
                default -> System.out.println("Choose a number from 1 to 9.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n=== MiniBank ===");
        System.out.println("1. Open account");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Transfer");
        System.out.println("5. Check balance");
        System.out.println("6. Transaction history");
        System.out.println("7. List accounts");
        System.out.println("8. End-of-day report");
        System.out.println("9. Exit");
    }

    private void openAccount() {
        String name = readText("Customer name: ");
        String email = readText("Email: ");
        String mobile = readText("Mobile: ");
        try {
            Customer customer = Customer.create(name, email, mobile);
            Account account = new Account(customer, 0);
            store.add(account);
            appendLog("OPEN", account, 0);
            saveAccounts();
            System.out.println("Account created: " + account.getAccountNumber()
                    + " | Customer ID: " + customer.customerId());
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        }
    }

    private void deposit() {
        Account account = findAccount();
        if (account == null) {
            return;
        }
        long amount = readPositiveAmount();
        if (!account.deposit(amount)) {
            System.out.println("Deposit declined.");
            return;
        }
        appendLog("DEPOSIT", account, amount);
        saveAccounts();
        System.out.println("Balance: " + account.getBalance());
    }

    private void withdraw() {
        Account account = findAccount();
        if (account == null) {
            return;
        }
        long amount = readPositiveAmount();
        if (!account.withdraw(amount)) {
            System.out.println("Withdrawal declined. Check the balance and amount.");
            return;
        }
        appendLog("WITHDRAW", account, amount);
        saveAccounts();
        System.out.println("Balance: " + account.getBalance());
    }

    private void transfer() {
        Account source = findAccount();
        if (source == null) {
            return;
        }
        Account destination = store.get(readText("Destination account number: "));
        if (destination == null) {
            System.out.println("Destination account not found.");
            return;
        }
        long amount = readPositiveAmount();
        if (!Account.transfer(source, destination, amount)) {
            System.out.println("Transfer declined. Check accounts and available balance.");
            return;
        }
        appendLog("TRANSFER_OUT", source, amount);
        appendLog("TRANSFER_IN", destination, amount);
        saveAccounts();
        System.out.println("Transfer complete.");
    }

    private void checkBalance() {
        Account account = findAccount();
        if (account != null) {
            System.out.println(account.getCustomer().name() + " | " + account.getAccountNumber()
                    + " | Balance: " + account.getBalance());
        }
    }

    private void showHistory() {
        Account account = findAccount();
        if (account != null) {
            for (String transaction : account.getTransactions()) {
                System.out.println(transaction);
            }
        }
    }

    private void listAccounts() {
        if (store.getAll().isEmpty()) {
            System.out.println("No accounts have been created.");
            return;
        }
        for (Account account : store.sortedByBalance()) {
            System.out.println(account.getAccountNumber() + " | " + account.getCustomer().name()
                    + " | " + account.getBalance());
        }
    }

    private void generateReport() {
        try {
            System.out.print(ReportGenerator.generate(logDirectory, reportFile));
        } catch (IOException exception) {
            System.out.println("Could not generate report: " + exception.getMessage());
        }
    }

    private Account findAccount() {
        Account account = store.get(readText("Account number: "));
        if (account == null) {
            System.out.println("Account not found.");
        }
        return account;
    }

    private String readText(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private int readInteger(String prompt) {
        System.out.print(prompt);
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException exception) {
            return -1;
        }
    }

    private long readPositiveAmount() {
        while (true) {
            System.out.print("Amount in whole rupees: ");
            try {
                long amount = Long.parseLong(scanner.nextLine().trim());
                if (amount > 0) {
                    return amount;
                }
            } catch (NumberFormatException exception) {
                System.out.println("Enter a whole number greater than zero.");
                continue;
            }
            System.out.println("Amount must be greater than zero.");
        }
    }

    private void loadAccounts() {
        if (!Files.exists(accountFile)) {
            return;
        }
        try {
            store.restore(StatePersister.load(accountFile));
        } catch (IOException | ClassNotFoundException | ClassCastException exception) {
            System.out.println("Could not load saved accounts: " + exception.getMessage());
        }
    }

    private void saveAccounts() {
        try {
            StatePersister.save(store.toArray(), accountFile);
        } catch (IOException exception) {
            System.out.println("Could not save accounts: " + exception.getMessage());
        }
    }

    private void appendLog(String action, Account account, long amount) {
        try {
            TransactionLog.append(transactionFile,
                    action + "|" + account.getAccountNumber() + "|" + amount);
        } catch (IOException exception) {
            System.out.println("Could not write transaction log: " + exception.getMessage());
        }
    }
}