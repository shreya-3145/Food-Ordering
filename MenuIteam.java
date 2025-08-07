package Project;

public class MenuIteam {
    private String name;
    private double price;

    public MenuIteam(String name, double price){
        this.name = name;
        this.price = price;
    }
    private String getName(){
        return name;
    }
    public double getPrice(){
        return price;
    }
    public  String toString(){
        return name + ": $" + price;
    }
}
