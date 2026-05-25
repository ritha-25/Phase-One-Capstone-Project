package Lab1.model;

import java.time.LocalDateTime;

public abstract class Account {
    private String id ;
    private double balance;
    private String accountype;
    private LocalDateTime createdAT;

    public Account(String id, double balance,String accountype) {
        this.id = id;
        this.balance = balance;
        this.accountype= accountype;
        this.createdAT=LocalDateTime.now();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void  checkbalance (){
        System.out.println("The balance is "+ balance);

    }

    public String getAccountype() {
        return accountype;
    }

    public LocalDateTime getCreatedAT() {
        return createdAT;
    }

    public abstract void withdrawal(double amount);

    public abstract void deposit(double amount);
    public abstract void processTransaction();

    @Override
    public String toString() {
        return "Account{" +
                "id='" + id + '\'' +
                ", balance=" + balance +
                ", accountype='" + accountype + '\'' +
                '}';
    }

}
