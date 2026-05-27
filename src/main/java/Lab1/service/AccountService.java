package Lab1.service;

import Lab1.model.*;
import java.util.*;

public class AccountService {

    private List<WalletAccount> wallets = new ArrayList<>();
    private List<SavingAccount> savings = new ArrayList<>();
    private Map<String, Customer> customers = new HashMap<>();
    private FileService file = new FileService();

    public void addCustomer(String id, String name, String address, String phone, int age, String pin, String email) {
        Customer c = new Customer(id, name, address, phone, age, pin, email);
        customers.put(id, c);
        System.out.println("  Customer registered: " + name);
    }

    public Customer findCustomer(String id) {
        return customers.get(id);
    }

    public void showCustomers() {
        if (customers.isEmpty()) { System.out.println("  No customers yet."); return; }
        System.out.println("\n  All Customers ");
        for (Customer c : customers.values()) System.out.println("  " + c);
    }

    public void createWallet(String id, String customerId, double balance, String phone) {
        wallets.add(new WalletAccount(id, customerId, balance, phone));
        file.save("WALLET|" + id + "|" + customerId + "|" + balance + "|" + phone);
        System.out.println("  Wallet created: " + id);
    }

    public void createSavings(String id, String customerId, double balance) {
        savings.add(new SavingAccount(id, customerId, balance));
        file.save("SAVINGS|" + id + "|" + customerId + "|" + balance);
        System.out.println("  Savings account created: " + id);
    }

    public WalletAccount findWallet(String id) {
        for (WalletAccount w : wallets) if (w.getId().equals(id)) return w;
        return null;
    }

    public SavingAccount findSavings(String id) {
        for (SavingAccount s : savings) if (s.getId().equals(id)) return s;
        return null;
    }

    public WalletAccount getCustomerWallet(String customerId) {
        for (WalletAccount w : wallets) if (w.getCustomerId().equals(customerId)) return w;
        return null;
    }

    public SavingAccount getCustomerSavings(String customerId) {
        for (SavingAccount s : savings) if (s.getCustomerId().equals(customerId)) return s;
        return null;
    }

    public WalletAccount findWalletByPhone(String phone) {
        for (WalletAccount w : wallets) if (w.getPhone().equals(phone)) return w;
        return null;
    }

    public void showCustomerAccounts(String customerId) {
        WalletAccount w = getCustomerWallet(customerId);
        SavingAccount s = getCustomerSavings(customerId);
        if (w != null) System.out.println("  Wallet  [" + w.getId() + "] : " + w.getBalance() + " RWF");
        if (s != null) System.out.println("  Savings [" + s.getId() + "] : " + s.getBalance() + " RWF  (Loan: " + s.getLoanBalance() + " RWF)");
        if (w == null && s == null) System.out.println("  No accounts found.");
    }

    public void showBalance(String id) {
        WalletAccount w = findWallet(id);
        if (w != null) System.out.println("  Balance: " + w.getBalance() + " RWF");
        else System.out.println("  Wallet not found.");
    }

    public void showAll() {
        System.out.println("\n  Wallets ");
        for (WalletAccount w : wallets) System.out.println("  " + w.getId() + " | Customer: " + w.getCustomerId() + " | " + w.getBalance() + " RWF");
        System.out.println("\n   Savings ");
        for (SavingAccount s : savings) System.out.println("  " + s.getId() + " | Customer: " + s.getCustomerId() + " | " + s.getBalance() + " RWF");
    }
}
