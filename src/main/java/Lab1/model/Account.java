package Lab1.model;

import java.time.LocalDateTime;

public abstract class Account {

    private String id;
    private String customerId;
    private String accountType;
    private double balance;
    private LocalDateTime createdAt;

    public Account(String id, String customerId, String accountType, double balance) {
        this.id = id;
        this.customerId = customerId;
        this.accountType = accountType;
        this.balance = balance;
        this.createdAt = LocalDateTime.now();
    }

    public abstract boolean deposit(double amount);
    public abstract boolean withdraw(double amount);
    public abstract String processTransaction(double amount, String type, String ref);
    public abstract double calculteFee(double amount);

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }

    public String getAccountType() { return accountType; }

    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }

    public LocalDateTime getCreatedAt() { return createdAt; }

    public void checkBalance() {
        System.out.println("Account " + id + " balance: " + balance + " RWF");
    }

    @Override
    public String toString() {
        return "Account{id='" + id + "', type='" + accountType + "', balance=" + balance + "}";
    }
}
