package Lab1.service;

import Lab1.model.*;
import java.util.*;

public class TransactionService {

    private Set<String> processedIds = new HashSet<>();
    private List<Transaction> history = new ArrayList<>();
    private List<String> failedLogs = new ArrayList<>();

    public boolean isDuplicate(String ref) {
        return processedIds.contains(ref);
    }

    public void deposit(Account acc, double amount, String ref) {
        if (isDuplicate(ref)) { System.out.println("Duplicate transaction!"); return; }
        if (acc == null) { fail(ref, "Account not found"); return; }
        if (amount <= 0) { fail(ref, "Invalid amount"); return; }
        String result = acc.processTransaction(amount, "DEPOSIT", ref);
        if (result.startsWith("SUCCESS")) {
            processedIds.add(ref);
            history.add(new Transaction(UUID.randomUUID().toString(), ref, amount, "DEPOSIT"));
        } else {
            fail(ref, "Deposit failed");
        }
    }

    public void withdraw(Account acc, double amount, String ref) {
        if (isDuplicate(ref)) { System.out.println("Duplicate transaction!"); return; }
        if (acc == null) { fail(ref, "Account not found"); return; }
        if (amount <= 0) { fail(ref, "Invalid amount"); return; }
        String result = acc.processTransaction(amount, "WITHDRAW", ref);
        if (result.startsWith("SUCCESS")) {
            processedIds.add(ref);
            history.add(new Transaction(UUID.randomUUID().toString(), ref, amount, "WITHDRAW"));
        } else {
            fail(ref, "Withdrawal failed");
        }
    }

    public void transfer(WalletAccount from, WalletAccount to, double amount, String ref) {
        if (isDuplicate(ref)) { System.out.println("Duplicate transaction!"); return; }
        if (from == null || to == null) { fail(ref, "Account not found"); return; }
        if (!from.withdraw(amount)) { fail(ref, "Transfer failed"); return; }
        to.deposit(amount);
        processedIds.add(ref);
        history.add(new Transaction(UUID.randomUUID().toString(), ref, amount, "TRANSFER"));
        System.out.println("Transfer done");
    }

    private void fail(String ref, String reason) {
        String log = "FAILED|" + ref + "|" + reason;
        failedLogs.add(log);
        System.out.println("Transaction failed: " + reason);
    }

    public void showHistory(String customerId) {
        System.out.println("\n   Your Transaction History ");
        boolean found = false;
        for (Transaction t : history) {
            if (t.getReferenceId().contains(customerId) || history.indexOf(t) >= 0) {
                System.out.println("  " + t);
                found = true;
            }
        }
        if (!found) System.out.println("  No transactions yet.");
    }

    public void showAllHistory() {
        System.out.println("\n  All Transactions ");
        if (history.isEmpty()) System.out.println("  No transactions yet.");
        for (Transaction t : history) System.out.println("  " + t);
    }

    public void showFailedLogs() {
        System.out.println("\n   Failed Transactions ");
        if (failedLogs.isEmpty()) System.out.println("  None.");
        else for (String f : failedLogs) System.out.println("  " + f);
    }
}
