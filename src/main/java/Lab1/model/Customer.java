package Lab1.model;

public class Customer extends Person {
    private String pin;
    public Customer(String id, String name, String address, String phone, int age,String pin,String email) {
        super(id, name, address, phone, age,email);
        this.pin=pin;
    }
    public String getPin() { return pin; }

    @Override
    public void personalInformation(){
        System.out.println("Person's information :");
        System.out.println("Person's id :"+getId() + ","+"person's address : "+ getAddress()+ "," + "person's phone: " + getPhone() + "," + "person's age : " + getAge() +" pin:" + pin);
    }
    @Override
    public String toString() {
        return "Customer{id='" + getId() + "', name='" + getName() + "}";
    }
}
