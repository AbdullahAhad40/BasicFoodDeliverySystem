package CSE201_Assignment;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class FoodDeliveryMain {
    public static void main(String[] args){
        int option;
        Scanner scanner = new Scanner(System.in);
        AddOrderMenu addMenu = new AddOrderMenu();
        ArrayList<Customer> customerList = new ArrayList<>();
        ArrayList<DeliveryMan> deliveryManList = new ArrayList<>();
        addMenu.setDeliveryManList(deliveryManList);

        do{
            System.out.println("=============================");
            System.out.println("Food Delivery System");
            System.out.println("=============================");
            System.out.println("\n1 to add customer");
            System.out.println("2 to add menu");
            System.out.println("3 to display menu");
            System.out.println("4 to order");
            System.out.println("5 to pay");
            System.out.println("6 to view all customer");
            System.out.println("7 to add deliveryman");
            System.out.println("8 to view all deliverymen");
            System.out.println("=============================");
            System.out.print("your choice: ");
            try {
                option = scanner.nextInt();
                scanner.nextLine();
                System.out.println("=============================");

                switch (option) {
                    case 1:
                        System.out.print("Enter name: ");
                        String name = scanner.nextLine();
                        System.out.print("Enter contact number: ");
                        int contact = scanner.nextInt();
                        scanner.nextLine();

                        Customer customer = new Customer(name, contact);
                        customerList.add(customer);
                        System.out.println("\nCustomer added successfully.");
                        break;
                    case 2:
                        addMenu.addMenu();
                        break;
                    case 3:
                        addMenu.displayMenu();
                        break;
                    case 4:
                        addMenu.displayMenu();
                        addMenu.orderFood();
                        break;
                    case 5:
                        addMenu.payment();
                        break;
                    case 6:
                        if (customerList.isEmpty()) {
                            System.out.println("\nNo customers available.");
                        }
                        else {
                            System.out.println("\n--------- Customer List ------------");
                            for (Customer i : customerList) {
                                i.displayCustomerInfo();
                                System.out.println("-----------------------------------");
                            }
                        }
                        break;
                    case 7:
                        System.out.print("Enter deliveryman name: ");
                        String deliveryName = scanner.nextLine();
                        System.out.print("Enter contact number: ");
                        int deliveryContact = scanner.nextInt();
                        scanner.nextLine();
                        DeliveryMan deliveryMan = new DeliveryMan(deliveryName, deliveryContact);
                        deliveryManList.add(deliveryMan);
                        System.out.println("\nDeliveryMan added successfully.");
                        break;

                    case 8:
                        if (deliveryManList.isEmpty()) {
                            System.out.println("\nNo deliverymen available.");
                        } else {
                            System.out.println("\n--- DeliveryMan List ---");
                            for (DeliveryMan d : deliveryManList) {
                                d.displayDeliveryManInfo();
                                System.out.println("------------------------");
                            }
                        }
                        break;
                    default:
                        System.err.println("\nINVALID CHOICE. TRY AGAIN.");
                }
            } catch (InputMismatchException e) {
                System.err.println("\nInvalid input. Please enter numbers only.");
                scanner.nextLine();
            }
        } while (true);
    }
}