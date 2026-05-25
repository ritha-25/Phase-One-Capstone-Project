package Lab1.model;

public abstract class Account {
    private String id ;
    private double balance;

    public Account(String id, double balance) {
        this.id = id;
        this.balance = balance;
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

    public void  checkbalance(){

    }


//    public void  withdrawal(){
//
//    }

//    public void  deposit(){ }

    public abstract void withdrawal(double amount);

    public abstract void deposit(double amount);
    public abstract void processTransaction();

    @Override
    public String toString() {
        return "Account{" +
                "id='" + id + '\'' +
                ", balance=" + balance +
                '}';
    }

}
