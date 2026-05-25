package Lab1.model;

public class SavingAccount extends Account {
//    private double amount;
    private double updatedbalance;

    public SavingAccount(String id, double balance) {
        super(id, balance);

        }



            @Override
            public void deposit(double amount){

            updatedbalance= getBalance()+amount;
                System.out.println("the depositited balance is "+updatedbalance);
            }
    @Override
    public void withdrawal(double amount) {
        if (amount>50000){
            System.out.println("you are not allowed to withdrawal the amount above 50,000 per day");
        }
        else{
             updatedbalance = getBalance()-amount;
            System.out.println("the balance is "+updatedbalance);
        }

    }

    @Override
    public void processTransaction() {

    }

}

