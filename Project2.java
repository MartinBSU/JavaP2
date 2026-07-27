import java.util.Scanner;
public class GroceryStore {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Displaying the category options
        System.out.println("Welcome to the Grocery Store!");
        System.out.println("Please select a category to buy from:");
        System.out.println("1. Fruits");
        System.out.println("2. Vegetables");
        System.out.println("3. Dairy");
        System.out.print("Please enter your choice (1-3): ");

        // Getting users choice of category
        int category = input.nextInt();

        // Displaying the items and their prices of the selected category based on choice
        System.out.println("\nPlease select an item to buy:");

        // Variable that will hold cost of selected item and one that holds item name and
        // then setting item variable and price based of this item that is selected
        double price = 0;
        String item = "";

        // Displaying item options based of choice
        switch (category) {
            case 1:
                System.out.println("1. Apple ($1.99)");
                System.out.println("2. Banana ($0.99)");
                System.out.print("Please enter your choice (1-2): ");
                int item_choice = input.nextInt();
                if (item_choice == 1){
                    price = 1.99;
                    item = "Apple";
                }
                else{
                    price = 0.99;
                    item = "Banana";
                }
                break;
            case 2:
                System.out.println("1. Carrot ($1.25)");
                System.out.println("2. Pepper ($0.75)");
                System.out.print("Please enter your choice (1-2): ");
                item_choice = input.nextInt();
                if (item_choice == 1){
                    price = 1.25;
                    item = "Carrot";
                }
                else{
                    price = 0.75;
                    item = "Pepper";
                }
                break;
            case 3:
                System.out.println("1. Yogurt ($1.49)");
                System.out.println("2. Cheese ($2.99)");
                System.out.print("Please enter your choice (1-2): ");
                item_choice = input.nextInt();
                if (item_choice == 1){
                    price = 1.49;
                    item = "Yogurt";
                }
                else{
                    price = 2.99;
                    item = "Cheese";
                }
                break;
        }

        // Getting how many items user would like and storing it
        System.out.print("\nHow many would you like to buy: ");
        int quantity = input.nextInt();

        // Printing outcome of whether there was more than 10 items and the prices
        if (quantity > 10){
            System.out.println("You have more than 10 items in your cart. A 10% discount is applied");
            System.out.println("Your total price for " + item + " (" + quantity + ") is: $" + price*quantity);
            System.out.println("Final price after discount: $" + (price*quantity)*.90);
        }
        else{
            System.out.println("Your total price for " + item + " (" + quantity + ") is: $" + price*quantity);
            System.out.println("Final price: $" + price*quantity);
        }
    }
}
