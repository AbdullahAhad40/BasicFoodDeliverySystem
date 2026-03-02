package CSE201_Assignment;

public class Customer extends User{
    static int idCounter = 1;

    Customer(String name, int contact){
        super(name, contact);
        setId(idCounter++);
    }

    public void displayCustomerInfo() {
        System.out.println("Customer Name: "+ getName());
        System.out.println("Customer ID: "+getId());
        System.out.println("Customer Contact number: "+ getContact());
    }
}
