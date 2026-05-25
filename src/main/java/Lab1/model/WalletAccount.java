package Lab1.model;

public class WalletAccount extends Account {
    private double newbalance;
    public WalletAccount(String id, double balance,String accountype) {
        super(id, balance,accountype);
    }
    @Override
    public void deposit(double amount) {
        try {
        if(amount>=0){
            newbalance=getBalance()+amount;
            setBalance(newbalance);
            System.out.println("Deposited amount is "+ newbalance);
        }else{
            System.out.println("please add money above zero");
        }
        }catch (Exception ex){
            ex.getMessage();
        }

    }


    @Override
    public void withdrawal(double amount) {
        try {
            if (amount<=0 || amount>getBalance()){
                newbalance=getBalance()-amount;
                setBalance(newbalance);
                System.out.println("you withdrwal"+newbalance);

            }
            else {
                System.out.println("invalid option ,please recheck your withdrawal amount");
            }

        }
        catch(Exception ex){ex.getMessage();

        }

        }
    public  String Transfermoney(String senderid,String Recevierid,double amount){
    return   System.out.print("invalid option ,please recheck your withdrawal amount"+amount);
    }



    @Override
    public void processTransaction() {

    }

}
