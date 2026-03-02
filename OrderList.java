package CSE201_Assignment;

public class OrderList{
    int orderSerial;
    String foodName;
    double foodPrice;
    int foodAmount;

    OrderList(String foodName, double foodPrice, int foodAmount, int orderSerial){
        this.foodName = foodName;
        this.foodPrice = foodPrice;
        this.foodAmount = foodAmount;
        this.orderSerial = orderSerial;
    }

}