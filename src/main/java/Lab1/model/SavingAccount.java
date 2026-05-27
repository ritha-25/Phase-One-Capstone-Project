package Lab1.model;

import java.time.LocalDate;

public class SavingAccount extends Account {

    private double dailyWithdrawn = 0;
    private String lastDate = LocalDate.now().toString();
    private double pendingAmount = 0;
    private double loanBalance = 0;

    public SavingAccount(String id, String customerId, double balance) {
        super(id, customerId, "SAVINGS", balance);
    }

    @Override
    public boolean deposit(double amount) {
        if (amount <= 0) return false;
        setBalance(getBalance() + amount);
        System.out.println("Deposited " + amount + " RWF. Balance: " + getBalance());
        return true;
    }

    @Override
    public boolean withdraw(double amount) {
        String today = LocalDate.now().toString();
        if (!today.equals(lastDate)) { dailyWithdrawn = 0; lastDate = today; }

        if (amount > 50000) { System.out.println("Max 50,000 RWF per day"); return false; }
        if (dailyWithdrawn + amount > 50000) { System.out.println("Daily limit reached"); return false; }

        double fee = calculteFee(amount);
        if (amount + fee > getBalance()) { System.out.println("Not enough balance"); return false; }

        pendingAmount = amount;
        System.out.println("Withdrawal of " + amount + " RWF requested (fee: " + fee + " RWF). Ready in 48h.");
        return true;
    }

    public void completeWithdrawal() {
        if (pendingAmount == 0) { System.out.println("No pending withdrawal"); return; }
        double fee = calculteFee(pendingAmount);
        setBalance(getBalance() - (pendingAmount + fee));
        dailyWithdrawn += pendingAmount;
        System.out.println("Withdrawal done. Balance: " + getBalance());
        pendingAmount = 0;
    }

    @Override
    public String processTransaction(double amount, String type, String ref) {
        boolean ok = false;
        if (type.equals("DEPOSIT")) ok = deposit(amount);
        else if (type.equals("WITHDRAW")) ok = withdraw(amount);
        return ok ? "SUCCESS|" + ref : "FAILED|" + ref;
    }

    @Override
    public double calculteFee(double amount) { return amount * 0.005; }

    public boolean takeLoan(double amount) {
        if (loanBalance > 0) { System.out.println("Repay existing loan first"); return false; }
        if (amount > getBalance() * 2) { System.out.println("Loan limit is 2x your balance"); return false; }
        loanBalance = amount;
        setBalance(getBalance() + amount);
        System.out.println("Loan of " + amount + " RWF approved. Balance: " + getBalance());
        return true;
    }

    public boolean repayLoan(double amount) {
        if (loanBalance == 0) { System.out.println("No active loan"); return false; }
        if (amount > getBalance()) { System.out.println("Not enough balance to repay"); return false; }
        setBalance(getBalance() - amount);
        loanBalance -= amount;
        if (loanBalance < 0) loanBalance = 0;
        System.out.println("Repaid " + amount + " RWF. Remaining loan: " + loanBalance + " RWF");
        return true;
    }

    public double getLoanBalance() { return loanBalance; }

    @Override
    public String toString() {
        return "SavingAccount{id='" + getId() + "', balance=" + getBalance() + ", loan=" + loanBalance + "}";
    }
}
