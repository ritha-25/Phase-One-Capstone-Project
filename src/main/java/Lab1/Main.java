package Lab1;

import Lab1.model.*;
import Lab1.service.*;
import java.util.Scanner;
import java.util.UUID;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static AccountService accService = new AccountService();
    static TransactionService txService = new TransactionService();

    public static void main(String[] args) {
        while (true) {
            System.out.println("     Welcome to IgirePay     ");
            System.out.println("  1. Register");
            System.out.println("  2. Login");
            System.out.println("  3. Admin");
            System.out.println("  4. Exit");

            System.out.print("  Choose: ");

            int choice = sc.nextInt();
            switch (choice) {
                case 1: register(); break;
                case 2: login(); break;
                case 3: adminLogin(); break;
                case 4: System.out.println("  Thank you for using IgirePay"); return;
                default: System.out.println("  Invalid option. Try again.");
            }
        }
    }
    static void register() {
        System.out.println("\n  Register New Account ");
        System.out.print("  Full Name    : "); String name = sc.next();
        System.out.print("  Phone Number : "); String phone = sc.next();
        System.out.print("  Email        : "); String email = sc.next();
        System.out.print("  Address      : "); String address = sc.next();
        System.out.print("  Age          : "); int age = sc.nextInt();
        System.out.print("  Create PIN   : "); String pin = sc.next();

        String customerId = "C" + (int)(Math.random() * 9000 + 1000);
        String walletId   = "W" + (int)(Math.random() * 9000 + 1000);

        accService.addCustomer(customerId, name, address, phone, age, pin, email);
        accService.createWallet(walletId, customerId, 0, phone);

        System.out.println("\n  Registration successful!");
        System.out.println("  Your Customer ID : " + customerId);
        System.out.println("  Your Wallet ID   : " + walletId);
        System.out.println("  Please save these IDs for login.");
    }
    static void login() {
        System.out.println("\n Login ");
        System.out.print("  Customer ID : "); String id = sc.next();
        System.out.print("  PIN         : "); String pin = sc.next();

        Customer customer = accService.findCustomer(id);
        if (customer == null || !customer.getPin().equals(pin)) {
            System.out.println("  Wrong ID or PIN. Please try again.");
            return;
        }

        System.out.println("\n  Welcome back, " + customer.getName() + "!");
        dashboard(customer);
    }


    static void dashboard(Customer customer) {
        while (true) {
            System.out.println("  Hello, " + customer.getName());
            System.out.println("  1. Check Balance");
            System.out.println("  2. Send Money");
            System.out.println("  3. Deposit");
            System.out.println("  4. Withdraw");
            System.out.println("  5. Savings & Loans");
            System.out.println("  6. Transaction History");
            System.out.println("  7. Logout");

            System.out.print("  Choose: ");

            int choice = sc.nextInt();
            switch (choice) {
                case 1: checkBalance(customer); break;
                case 2: sendMoney(customer); break;
                case 3: deposit(customer); break;
                case 4: withdraw(customer); break;
                case 5: savingsAndLoans(customer); break;
                case 6: txService.showHistory(customer.getId()); break;
                case 7: System.out.println("  Logged out."); return;
                default: System.out.println("  Invalid option.");
            }
        }
    }

    static void checkBalance(Customer customer) {
        System.out.println("\n Your Balances ");
        accService.showCustomerAccounts(customer.getId());
    }

    static void sendMoney(Customer customer) {
        System.out.println("\n Send Money ");
        WalletAccount myWallet = accService.getCustomerWallet(customer.getId());
        if (myWallet == null) { System.out.println("  You have no wallet."); return; }

        System.out.println("  Your balance: " + myWallet.getBalance() + " RWF");
        System.out.print("  Recipient Phone Number : "); String toPhone = sc.next();
        System.out.print("  Amount (RWF)           : "); double amount = sc.nextDouble();

        WalletAccount toWallet = accService.findWalletByPhone(toPhone);
        if (toWallet == null) { System.out.println("  Recipient not found."); return; }

        System.out.println("  Sending " + amount + " RWF to " + toPhone + "...");
        System.out.print("  Confirm? (1=Yes  2=No) : ");
        if (sc.nextInt() != 1) { System.out.println("  Cancelled."); return; }

        String ref = UUID.randomUUID().toString();
        txService.transfer(myWallet, toWallet, amount, ref);
        System.out.println("  Reference ID: " + ref);
    }

    static void deposit(Customer customer) {
        System.out.println("\n Deposit Money ");
        System.out.println("  1. To Wallet");
        System.out.println("  2. To Savings");
        System.out.print("  Choose: ");
        int choice = sc.nextInt();

        System.out.print("  Amount (RWF): "); double amount = sc.nextDouble();
        String ref = UUID.randomUUID().toString();

        if (choice == 1) {
            WalletAccount w = accService.getCustomerWallet(customer.getId());
            if (w == null) { System.out.println("  No wallet found."); return; }
            txService.deposit(w, amount, ref);
        } else if (choice == 2) {
            SavingAccount s = accService.getCustomerSavings(customer.getId());
            if (s == null) { System.out.println("  No savings account found."); return; }
            txService.deposit(s, amount, ref);
        }
        System.out.println("  Reference ID: " + ref);
    }

    static void withdraw(Customer customer) {
        System.out.println("\n Withdraw Money ");
        System.out.println("  1. From Wallet");
        System.out.println("  2. From Savings");
        System.out.print("  Choose: ");
        int choice = sc.nextInt();

        System.out.print("  Amount (RWF): "); double amount = sc.nextDouble();
        String ref = UUID.randomUUID().toString();

        if (choice == 1) {
            WalletAccount w = accService.getCustomerWallet(customer.getId());
            if (w == null) { System.out.println("  No wallet found."); return; }
            txService.withdraw(w, amount, ref);
        } else if (choice == 2) {
            SavingAccount s = accService.getCustomerSavings(customer.getId());
            if (s == null) { System.out.println("  No savings account found."); return; }
            txService.withdraw(s, amount, ref);
        }
        System.out.println("  Reference ID: " + ref);
    }

    static void savingsAndLoans(Customer customer) {
        SavingAccount s = accService.getCustomerSavings(customer.getId());

        if (s == null) {
            System.out.println("\n  You have no savings account.");
            System.out.print("  Would you like to open one? (1=Yes  2=No): ");
            if (sc.nextInt() == 1) {
                String savId = "S" + (int)(Math.random() * 9000 + 1000);
                accService.createSavings(savId, customer.getId(), 0);
                s = accService.getCustomerSavings(customer.getId());
            } else return;
        }

        while (true) {
            System.out.println("\n Savings / Loans ---");
            System.out.println("  Savings Balance : " + s.getBalance() + " RWF");
            System.out.println("  Loan Balance    : " + s.getLoanBalance() + " RWF");
            System.out.println("  -------------------------");
            System.out.println("  1. Deposit to Savings");
            System.out.println("  2. Withdraw from Savings");
            System.out.println("  3. Complete Pending Withdrawal");
            System.out.println("  4. Request a Loan");
            System.out.println("  5. Repay Loan");
            System.out.println("  6. Back");
            System.out.print("  Choose: ");

            int choice = sc.nextInt();
            String ref = UUID.randomUUID().toString();

            switch (choice) {
                case 1:
                    System.out.print("  Amount (RWF): "); double dAmt = sc.nextDouble();
                    txService.deposit(s, dAmt, ref);
                    System.out.println("  Reference ID: " + ref);
                    break;
                case 2:
                    System.out.print("  Amount (RWF): "); double wAmt = sc.nextDouble();
                    txService.withdraw(s, wAmt, ref);
                    System.out.println("  Reference ID: " + ref);
                    break;
                case 3:
                    s.completeWithdrawal();
                    break;
                case 4:
                    System.out.print("  Loan Amount (RWF): "); double lAmt = sc.nextDouble();
                    s.takeLoan(lAmt);
                    break;
                case 5:
                    System.out.print("  Repay Amount (RWF): "); double rAmt = sc.nextDouble();
                    s.repayLoan(rAmt);
                    break;
                case 6: return;
                default: System.out.println("  Invalid option.");
            }
        }
    }


    static void adminLogin() {
        System.out.print("\n  Admin PIN: ");
        String pin = sc.next();
        if (!pin.equals("admin123")) { System.out.println("  Wrong admin PIN."); return; }
        adminDashboard();
    }

    static void adminDashboard() {
        while (true) {
            System.out.println("       Admin Dashboard       ");
            System.out.println("  1. View All Customers");
            System.out.println("  2. View All Accounts");
            System.out.println("  3. View All Transactions");
            System.out.println("  4. View Failed Transactions");
            System.out.println("  5. Back");
            System.out.print("  Choose: ");

            int choice = sc.nextInt();
            switch (choice) {
                case 1: accService.showCustomers(); break;
                case 2: accService.showAll(); break;
                case 3: txService.showAllHistory(); break;
                case 4: txService.showFailedLogs(); break;
                case 5: return;
                default: System.out.println("  Invalid option.");
            }
        }
    }
}
