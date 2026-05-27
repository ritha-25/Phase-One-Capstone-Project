package Lab1.model;

public class WalletAccount extends Account {

    private String phone;

    public WalletAccount(String id, String customerId, double balance, String phone) {
        super(id, customerId, "WALLET", balance);
        this.phone = phone;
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
        double fee = calculteFee(amount);
        if (amount + fee > getBalance()) { System.out.println("Not enough balance"); return false; }
        setBalance(getBalance() - (amount + fee));
        System.out.println("Withdrew " + amount + " RWF, fee " + fee + " RWF. Balance: " + getBalance());
        return true;
    }

    @Override
    public String processTransaction(double amount, String type, String ref) {
        boolean ok = false;
        if (type.equals("DEPOSIT")) ok = deposit(amount);
        else if (type.equals("WITHDRAW")) ok = withdraw(amount);
        return ok ? "SUCCESS|" + ref : "FAILED|" + ref;
    }

    @Override
    public double calculteFee(double amount) { return amount * 0.01; }

    public boolean sendMoney(WalletAccount to, double amount) {
        if (!withdraw(amount)) return false;
        to.deposit(amount);
        System.out.println("Sent " + amount + " RWF to " + to.phone);
        return true;
    }

    public String getPhone() { return phone; }

    @Override
    public String toString() {
        return "WalletAccount{id='" + getId() + "', phone='" + phone + "', balance=" + getBalance() + "}";
    }
}
