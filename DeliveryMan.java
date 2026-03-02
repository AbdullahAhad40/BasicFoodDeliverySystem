package CSE201_Assignment;

public class DeliveryMan extends User {
    static int idCounter = 1;

    public DeliveryMan(String name, int contact) {
        super(name, contact);
        setId(idCounter++);
    }

    public void displayDeliveryManInfo() {
        System.out.println("DeliveryMan Name: "+getName());
        System.out.println("DeliveryMan ID: "+getId());
        System.out.println("DeliveryMan Contact number: "+getContact());
    }
}