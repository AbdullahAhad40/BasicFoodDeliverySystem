package CSE201_Assignment;

public class Menu{
    String foodName;
    double foodPrice;
    int foodCount;
    int listCount;

    Menu(String foodName, double foodPrice, int foodCount, int listCount){
        this.foodName = foodName;
        this.foodPrice = foodPrice;
        this.foodCount = foodCount;
        this.listCount = listCount;
    }

    public void displayMenuInfo(){
        System.out.println(listCount+"\t\t"+foodName+"\t\t"+foodPrice+"\t\t"+foodCount);
    }
}
