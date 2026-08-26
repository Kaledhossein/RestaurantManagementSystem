import java.util.Scanner;

public class RestaurantManagementSystem {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);

        //Show the available dishes and promot user to choose
        System.out.println("Available dishes");
        System.out.println("1 - Pizza");
        System.out.println("2 - Burger");
        System.out.println("3 - Pasta");

        //Prompt the user to choose a dish
        System.out.println("Enter the number of the dish");

        //collect the information from user
        int dish = input.nextInt();

        //Variables to store the dish names and price
        String dishName; 
        double price;
           
        switch (dish){
         case 1 -> {
            dishName = "Pizza";
            price = 18.99;
            }
        
        case 2 -> {
            dishName = "Burger";
            price = 5.99;
            }

        case 3 -> {
            dishName = "Pasta";
            price = 8.99;
            }    

        default -> {
            System.out.println("Number invalid");
            return;
            }
        
        }
    
        //Pront the user to insert their age
        System.out.println("Please tell us your age");
        int age = input.nextInt();

        if (age < 12){
            price *= 0.70;
        }
        
        System.out.println();
        System.out.println("Order Summary");
        System.out.println("---------------");
        System.out.println("Dish: " + dishName);
        System.out.printf("Price: $%.2f", price);
        System.out.println("Discount applied: " + (age < 12 ? "Yes": "No"));

        input.close();
    
    }
}
