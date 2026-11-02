import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

public class Account implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final AtomicLong NEXT_NUMBER = new AtomicLong();
    private static final Object TRANSFER_LOCK = new Object();

    private final String accountNumber;
    private final Customer customer;
    private final List<String> transactions = new ArrayList<>();
    private long balance;
    private boolean active = true;

    public Account(Customer customer, long openingBalance) {
        if (customer == null || openingBalance < 0) {
            throw new IllegalArgumentException("A customer and non-negative opening balance are required.");
        }
        accountNumber = String.format("AC%04d", NEXT_NUMBER.incrementAndGet());
        this.customer = customer;
        balance = openingBalance;
        addTransaction("OPEN", openingBalance);
    }

    static void updateSequence(Account[] accounts) {
        long highest = 0;
        for (Account account : accounts) {
            try {
                highest = Math.max(highest, Long.parseLong(account.accountNumber.substring(2)));
            } catch (NumberFormatException | IndexOutOfBoundsException ignored) {
            }
        }
        NEXT_NUMBER.accumulateAndGet(highest, Math::max);
    }

    public synchronized boolean deposit(long amount) {
        if (!active || amount <= 0) {
            return false;
        }
        try {
            balance = Math.addExact(balance, amount);
        } catch (ArithmeticException exception) {
            return false;
        }
        addTransaction("DEPOSIT", amount);
        return true;
    }

    public synchronized boolean withdraw(long amount) {
        if (!active || amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        addTransaction("WITHDRAW", amount);
        return true;
    }

    public static boolean transfer(Account source, Account destination, long amount) {
        if (source == null || destination == null || source == destination || amount <= 0) {
            return false;
        }
        synchronized (TRANSFER_LOCK) {
            synchronized (source) {
                synchronized (destination) {
                    if (!source.active || !destination.active || amount > source.balance) {
                        return false;
                    }
                    try {
                        destination.balance = Math.addExact(destination.balance, amount);
                    } catch (ArithmeticException exception) {
                        return false;
                    }
                    source.balance -= amount;
                    source.addTransaction("TRANSFER_OUT", amount);
                    destination.addTransaction("TRANSFER_IN", amount);
                    return true;
                }
            }
        }
    }

    private void addTransaction(String type, long amount) {
        transactions.add(LocalDateTime.now() + "|" + type + "|" + accountNumber + "|" + amount);
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public Customer getCustomer() {
        return customer;
    }

    public synchronized long getBalance() {
        return balance;
    }

    public synchronized boolean isActive() {
        return active;
    }

    public synchronized List<String> getTransactions() {
        return Collections.unmodifiableList(new ArrayList<>(transactions));
    }
}