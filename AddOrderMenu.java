package CSE201_Assignment;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class AddOrderMenu implements Payment{
    ArrayList<Menu> menuList = new ArrayList<>();
    ArrayList<OrderList> orderList = new ArrayList<>();
    ArrayList<DeliveryMan> deliveryManList = new ArrayList<>();

    public void setDeliveryManList(ArrayList<DeliveryMan> deliveryManList) {
        this.deliveryManList = deliveryManList;
    }

    Scanner scanner = new Scanner(System.in);
    int listCount = 0;
    int orderTracking = 0;
    int deliveryManId = 0;

    public void addMenu(){
        try{
            System.out.print("\nEnter Food: ");
            String foodName = scanner.nextLine();
            System.out.print("Enter Price: ");
            double foodPrice = scanner.nextDouble();
            System.out.print("Enter Amount of food: ");
            int foodCount = scanner.nextInt();
            scanner.nextLine();
            listCount++;

            menuList.add(new Menu(foodName, foodPrice, foodCount, listCount));
        }
        catch (InputMismatchException e){
            System.err.println("Invalid input type");
        }
    }

    public void orderFood(){
        try{
            System.out.print("\nEnter Serial number of Food: ");
            int serial = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Enter amount: ");
            int amount = scanner.nextInt();
            scanner.nextLine();
            for (int i = 0; i < menuList.size(); i++) {
                if(serial == menuList.get(i).listCount){
                    System.out.println("\n"+amount+" "+menuList.get(i).foodName+" has been ordered at tk"+menuList.get(i).foodPrice+" each");
                    orderList.add(new OrderList(menuList.get(i).foodName, menuList.get(i).foodPrice, amount, serial));
                    orderTracking++;
                }
            }
            if(orderTracking == 0){
                System.out.println("\nNo such item found");
            }
        }
        catch (InputMismatchException e){
            System.err.println("Invalid input type");
        }
    }
    @Override
    public void payment() {
        if(orderTracking == 0){
            System.out.println("\nYou have not ordered anything!");
            System.out.println("Come again later after ordering something!");
            System.out.println("Thank you!");
        }
        else{
            int isPaying = 1;
            double bill;
            System.out.println("\nYou have ordered...");
            for (int i = 0; i < orderList.size(); i++) {
                System.out.println((i+1)+" "+orderList.get(i).foodName+" -> "+orderList.get(i).foodAmount+" piece");
            }
            double total = 0;
            for (int i = 0; i < orderList.size(); i++) {
                total = total + (orderList.get(i).foodPrice * orderList.get(i).foodAmount);
                System.out.println("\nYour total bill is: "+total+"tk");
            }
            System.out.print("\nEnter amount to pay: ");
            bill = scanner.nextInt();
            scanner.nextLine();

            if(bill<=0){
                System.err.println("\nInvalid amount");
            }
            else{
                if(bill == total){
                    System.out.println("\nPaid...Thank You!");
                    isPaying = 0;

                    if (deliveryManList.isEmpty()) {
                        System.out.println("\nSorry, no deliveryman is available right now.");
                    }
                    else {
                        DeliveryMan assigned = deliveryManList.get(deliveryManId % deliveryManList.size());
                        System.out.println("\nA deliveryman will be with you in a moment");
                        System.out.println("Deliveryman details:\n");
                        assigned.displayDeliveryManInfo();
                        deliveryManId++;
                    }
                }
                else if(bill < total){
                    double due = total - bill;
                    System.out.println("\nYou have due: "+due+"tk");
                    return;
                }
                else{
                    double change = bill - total;
                    System.out.println("\nHere's your change: "+change+"tk");
                    System.out.println("\nThank you");
                    isPaying = 0;
                }
            }
            for (int i = 0; i < menuList.size(); i++) {
                for (int j = 0; j < orderList.size(); j++) {
                    if(menuList.get(i).listCount == orderList.get(j).orderSerial){
                        menuList.get(i).foodCount = menuList.get(i).foodCount - orderList.get(j).foodAmount;
                    }
                }
            }
            if(isPaying == 0){
                orderList.clear();
                orderTracking = 0;
            }
        }
    }

    public void displayMenu(){
        System.out.println("#\t\tName\t\tPrice\t\tAvailable");
        System.out.println("------------------------------------------");
        for(int i = 0; i<menuList.size(); i++){
            menuList.get(i).displayMenuInfo();
        }
    }
}
