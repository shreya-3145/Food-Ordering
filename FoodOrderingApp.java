package Project;
import  java.util.Scanner;
public class FoodOrderingApp {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        MenuIteam burger = new MenuIteam("Burger", 5.99);
        MenuIteam pizza = new MenuIteam("Pizza", 8.99);
        MenuIteam soda = new MenuIteam("Soda", 1.99);

        Order order = new Order();

        System.out.println("Welcome to the Food Ordering System...!");
        System.out.println("1. Burger - $5.99");
        System.out.println("2. Pizza - 8.99");
        System.out.println("3. Soda - 1.99");
        System.out.println("Enter the number of the iteam you want to add to your order (0 to finish): ");

        int choice;
        do {
            choice = input.nextInt();
            switch (choice){
                case 1:
                    order.addIteam(burger);
                    System.out.println("Burger added to your order.");
                    break;
                case 2:
                    order.addIteam(pizza);
                    System.out.println("Pizza added to your order.");
                    break;
                case 3:
                    order.addIteam(soda);
                    System.out.println("Soda added to your order.");
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid choice. Please try again");
            }
        }while (choice!= 0);
        System.out.println(order);
    }
}
