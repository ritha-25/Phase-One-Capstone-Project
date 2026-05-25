package Lab1.model;

public class WalletAccount extends Account {
    private double newbalance;
    public WalletAccount(String id, double balance) {
        super(id, balance);
    }
    @Override
    public void deposit(double amount) {
    newbalance=getBalance()+amount;
    }

    @Override
    public void withdrawal(double amount) {
        newbalance=getBalance()-amount;

    }



    @Override
    public void processTransaction() {

    }

}
