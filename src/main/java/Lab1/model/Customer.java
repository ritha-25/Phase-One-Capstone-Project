package Lab1.model;

public class Customer extends Person {
    private int pin;
    public Customer(String id, String name, String address, String phone, int age,int pin) {
        super(id, name, address, phone, age);
        this.pin=pin;
    }
    @Override
    public void personalInformation(){
        System.out.println("Person's information :");
        System.out.println("Person's id :"+getId() + ","+"person's address : "+ getAddress()+ "," + "person's phone: " + getPhone() + "," + "person's age : " + getAge() +" pin:" + pin);
    }

    @Override
    public String toString() {
        return "Customer{" +
                "pin=" + pin +
                '}';
    }
}
