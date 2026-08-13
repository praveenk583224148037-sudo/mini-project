import java.util.ArrayList;
import java.util.Scanner;

class Food {
    String name;
    String category;
    String district;
    double price;

    Food(String name, String category, String district, double price) {
        this.name = name;
        this.category = category;
        this.district = district;
        this.price = price;
    }

    void display() {
        System.out.println("-----------------------------------");
        System.out.println("Food       : " + name);
        System.out.println("Category   : " + category);
        System.out.println("District   : " + district);
        System.out.println("Price      : Rs." + price);
    }
}

public class TamilParambariyaUnavuKadai {

    static ArrayList<Food> foods = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        addFoods();

        int choice;

        System.out.println("==========================================");
        System.out.println("     TAMIL PARAMBARIYA UNAVU KADAI");
        System.out.println("==========================================");

        do {
            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. View All Foods");
            System.out.println("2. Search Food");
            System.out.println("3. View Foods by Category");
            System.out.println("4. View Foods by District");
            System.out.println("5. Food Details");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    viewAllFoods();
                    break;

                case 2:
                    searchFood();
                    break;

                case 3:
                    viewByCategory();
                    break;

                case 4:
                    viewByDistrict();
                    break;

                case 5:
                    foodDetails();
                    break;

                case 6:
                    System.out.println("\nThank you for visiting!");
                    System.out.println("Tamil Parambariya Unavu Kadai");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        scanner.close();
    }

    // Add traditional foods
    static void addFoods() {

        foods.add(new Food(
                "Kambu Koozh",
                "Breakfast",
                "Madurai",
                40
        ));

        foods.add(new Food(
                "Ragi Kali",
                "Breakfast",
                "Salem",
                50
        ));

        foods.add(new Food(
                "Dindigul Biryani",
                "Lunch",
                "Dindigul",
                180
        ));

        foods.add(new Food(
                "Tirunelveli Halwa",
                "Sweet",
                "Tirunelveli",
                100
        ));

        foods.add(new Food(
                "Kuzhi Paniyaram",
                "Snacks",
                "Chettinad",
                60
        ));

        foods.add(new Food(
                "Kothu Parotta",
                "Dinner",
                "Madurai",
                120
        ));

        foods.add(new Food(
                "Pongal",
                "Breakfast",
                "Thanjavur",
                50
        ));

        foods.add(new Food(
                "Jigarthanda",
                "Drink",
                "Madurai",
                80
        ));
    }

    // Display all foods
    static void viewAllFoods() {

        System.out.println("\n========== ALL TRADITIONAL FOODS ==========");

        for (Food food : foods) {
            food.display();
        }
    }

    // Search food
    static void searchFood() {

        System.out.print("\nEnter food name: ");
        String search = scanner.nextLine().toLowerCase();

        boolean found = false;

        for (Food food : foods) {

            if (food.name.toLowerCase().contains(search)) {
                food.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Food not found!");
        }
    }

    // Category search
    static void viewByCategory() {

        System.out.println("\nCategories:");
        System.out.println("1. Breakfast");
        System.out.println("2. Lunch");
        System.out.println("3. Dinner");
        System.out.println("4. Snacks");
        System.out.println("5. Sweet");
        System.out.println("6. Drink");

        System.out.print("Enter category: ");
        String category = scanner.nextLine();

        boolean found = false;

        for (Food food : foods) {

            if (food.category.equalsIgnoreCase(category)) {
                food.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No food found in this category.");
        }
    }

    // District search
    static void viewByDistrict() {

        System.out.print("\nEnter district: ");
        String district = scanner.nextLine();

        boolean found = false;

        for (Food food : foods) {

            if (food.district.equalsIgnoreCase(district)) {
                food.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No traditional food found for this district.");
        }
    }

    // Food details
    static void foodDetails() {

        System.out.print("\nEnter food name: ");
        String name = scanner.nextLine();

        boolean found = false;

        for (Food food : foods) {

            if (food.name.equalsIgnoreCase(name)) {

                System.out.println("\n========== FOOD DETAILS ==========");
                System.out.println("Name       : " + food.name);
                System.out.println("Category   : " + food.category);
                System.out.println("District   : " + food.district);
                System.out.println("Price      : Rs." + food.price);

                System.out.println("\nTraditional Importance:");
                System.out.println(
                    food.name +
                    " is a traditional Tamil food that represents " +
                    "the culture and food heritage of Tamil Nadu."
                );

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Food not found!");
        }
    }
}