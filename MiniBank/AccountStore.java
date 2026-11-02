import java.util.ArrayList;
import java.util.Comparator;
import java.util.concurrent.ConcurrentHashMap;

public class AccountStore {
    private final ConcurrentHashMap<String, Account> accounts = new ConcurrentHashMap<>();

    public boolean add(Account account) {
        return accounts.putIfAbsent(account.getAccountNumber(), account) == null;
    }

    public Account get(String accountNumber) {
        return accounts.get(accountNumber);
    }

    public ArrayList<Account> getAll() {
        ArrayList<Account> result = new ArrayList<>(accounts.values());
        result.sort(Comparator.comparing(Account::getAccountNumber));
        return result;
    }

    public ArrayList<Account> sortedByBalance() {
        ArrayList<Account> result = getAll();
        result.sort(Comparator.comparingLong(Account::getBalance).reversed()
                .thenComparing(Account::getAccountNumber));
        return result;
    }

    public void restore(Account[] savedAccounts) {
        accounts.clear();
        for (Account account : savedAccounts) {
            accounts.put(account.getAccountNumber(), account);
            Customer.updateSequence(account.getCustomer().customerId());
        }
        Account.updateSequence(savedAccounts);
    }

    public Account[] toArray() {
        return getAll().toArray(Account[]::new);
    }
}