package Bank;

import java.util.*;

public class BankAccounts {

    private Map<Long, Deque<Transaction>> accountHistory;
    private double balance;
    private long accountNumber;
    private HashMap<String, Long> uniqueUser;
    private HashSet<Long> uniqueAccountNumber;


    public BankAccounts() {
        accountHistory = new HashMap<>();
        uniqueUser = new HashMap<>();
        uniqueAccountNumber = new HashSet<>(6);

    }

    public void createBankAccount(Users users) {
        String username = users.getUsername();
        if (uniqueUser.containsKey(username)) {
            System.out.println("Bank Account already exists for username: " + username);
            return;
        }
        do {
            this.accountNumber = (long) (Math.random() * 900_000) + 100_000;
        } while (uniqueAccountNumber.contains(this.accountNumber));
        uniqueAccountNumber.add(this.accountNumber);
        uniqueUser.put(username, this.accountNumber);
        accountHistory.put(this.accountNumber, new ArrayDeque<>());
        System.out.println("Bank Account created successfully:");
        System.out.printf("User name: %s\nUser Account number: %d%n", username, accountNumber);

    }


    public void deposit(String username, long accountNumber, double amount) {

        if (!uniqueUser.containsKey(username)) {
            System.out.println("No account number found for the username: " + username);
            return;
        }

        if (amount >= 0 && accountNumber == uniqueUser.get(username)) {
            balance += amount;
            accountHistory.get(accountNumber).add(new Transaction(Transaction.TransactionType.DEPOSIT, amount));
            System.out.printf("Deposit of %.2f to accountNumber %d is successful\n", amount, accountNumber);
            System.out.println("Available balance : " + balance);
        } else {
            System.out.println("Invalid account number or amount");
        }
    }

    public void withdraw(String username, long accountNumber, double amount){
        if (!uniqueUser.containsKey(username)) {
            System.out.println("No account number found for the username: " + username);
            return;
        }
        if(balance >= 0 && amount <= balance &&  accountNumber == uniqueUser.get(username)){
            balance -= amount;
            accountHistory.get(accountNumber).add(new Transaction(Transaction.TransactionType.WITHDRAW, amount));
            System.out.printf("Withdraw of %.2f from accountNumber %d is Suceessful\n", amount,accountNumber);
            System.out.println("Available balance : " + balance);
        }else {
            System.out.println("Invalid account number or amount");
        }
    }
    public void accountHistory(String username, long accountNumber){
        if (!uniqueUser.containsKey(username)) {
            System.out.println("No account number found for the username: " + username);
            return;
        }
        Deque<Transaction> history = accountHistory.get(accountNumber);
        if (history == null || history.isEmpty()) {
            System.out.println("No transactions found for this account.");
            return;
        }
        for (Transaction t : history) {
            System.out.println(t);
        }
    }
    public boolean hasAccount(String username) {
        return uniqueUser.containsKey(username);
    }

}
