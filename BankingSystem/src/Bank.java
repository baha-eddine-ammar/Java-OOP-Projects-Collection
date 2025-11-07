import java.util.*;

public class Bank {
    private String name;
    private Map<String, Account> accounts = new HashMap<>();

    public Bank(String name) { this.name = name; }

    public void addAccount(Account account) {
        accounts.put(account.getAccountNumber(), account);
    }

    public Account getAccount(String accNum) {
        return accounts.get(accNum);
    }

    public void transfer(String from, String to, double amount) {
        Account a = accounts.get(from);
        Account b = accounts.get(to);
        if (a == null || b == null) {
            System.out.println("Invalid account(s).");
            return;
        }
        a.withdraw(amount);
        b.deposit(amount);
    }
}
