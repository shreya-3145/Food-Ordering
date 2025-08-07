package Project;
import  java.util.ArrayList;
public class Order {
    private ArrayList<MenuIteam> iteams;

    public Order(){
        this.iteams = new ArrayList<>();
    }
    public void addIteam(MenuIteam iteam){
        iteams.add(iteam);
    }
    public double getTotal(){
        double total =0;
        for (MenuIteam iteam: iteams){
            total += iteam.getPrice();
        }
        return total;
    }

    public String toString(){
        StringBuilder orederDetails = new StringBuilder("Order Details: \n");
        for (MenuIteam iteam: iteams){
            orederDetails.append(iteam.toString()).append("\n");
        }
        orederDetails.append("Total: $").append(getTotal());
        return orederDetails.toString();
    }
}
