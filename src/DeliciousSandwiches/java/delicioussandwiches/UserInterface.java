package delicioussandwiches;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Scanner;

public class UserInterface {

    private Scanner scanner = new Scanner(System.in);
    private ReceiptWriter receiptWriter = new ReceiptWriter();

    // ==========================
    // HOME SCREEN
    // ==========================

    public void displayHomeScreen() {

        while (true) {

            System.out.println("\n===== WELCOME TO DELI-cious =====");
            System.out.println("1) New Order");
            System.out.println("0) Exit");

            int choice = readChoice(0, 1);

            if (choice == 1) {

                displayOrderScreen();

            } else {

                System.out.println("Thank you for visiting!");
                scanner.close();
                return;
            }
        }
    }

    // ==========================
    // ORDER SCREEN
    // ==========================

    private void displayOrderScreen() {

        // Create a new order for the customer.
        Order order = new Order();

        while (true) {

            // Display current items in the order.
            System.out.println("\n" + order.getOrderDetails());

            System.out.println("1) Add Sandwich");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Chips");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");

            int choice = readChoice(0, 4);

            switch (choice) {

                case 1:
                    order.addItem(addSandwich());
                    break;

                case 2:
                    order.addItem(addDrink());
                    break;

                case 3:
                    order.addItem(addChips());
                    break;

                case 4:
                    if (checkout(order)) {
                        return;
                    }
                    break;

                case 0:
                    System.out.println("Order canceled.");
                    return;
            }
        }
    }

    // ==========================
    // ADD SANDWICH
    // ==========================

    private Sandwich addSandwich() {

        // Select bread.
        String bread = chooseOption("Select bread:",
                new String[]{"White", "Wheat", "Rye", "Wrap"});

        // Select sandwich size.
        String size = chooseOption("Select sandwich size:",
                new String[]{"4", "8", "12"});

        // Create a sandwich object.
        Sandwich sandwich =
                new Sandwich(bread, Integer.parseInt(size));

        // Select meat toppings.
        addToppings(sandwich, "Meat", new String[]{
                "Steak",
                "Ham",
                "Salami",
                "Roast beef",
                "Chicken",
                "Bacon"
        });

        // Select cheese toppings.
        addToppings(sandwich, "Cheese", new String[]{
                "American",
                "Provolone",
                "Cheddar",
                "Swiss"
        });

        // Select regular toppings.
        addToppings(sandwich, "Topping", new String[]{
                "Lettuce",
                "Peppers",
                "Onions",
                "Tomatoes",
                "Jalapeños",
                "Cucumbers",
                "Pickles",
                "Guacamole",
                "Mushrooms"
        });

        // Select sauces.
        addToppings(sandwich, "Sauce", new String[]{
                "Mayo",
                "Mustard",
                "Ketchup",
                "Italian",
                "Thousand island",
                "Vinaigrette"
        });

        // Select sides.
        addToppings(sandwich, "Side", new String[]{
                "Au jus",
                "Sauce"
        });

        // Ask whether the customer wants it toasted.
        sandwich.setToasted(
                askYesNo("Would you like it toasted?"));

        System.out.println("Sandwich added.");

        return sandwich;
    }

    // ==========================
    // ADD TOPPINGS
    // ==========================

    // Reusable method for all topping categories.
    private void addToppings(Sandwich sandwich,
                             String category,
                             String[] options) {

        // Keep track of already selected toppings.
        boolean[] selected = new boolean[options.length];

        while (true) {

            System.out.println("\nSelect " + category
                    + " (choose 0 when done):");

            printOptions(options);

            System.out.println("0) Done");

            int choice = readChoice(0, options.length);

            // Finish selecting toppings.
            if (choice == 0) {
                return;
            }

            int index = choice - 1;

            // Prevent duplicate selections.
            if (selected[index]) {

                System.out.println(
                        "Already selected. Choose another option.");

                continue;
            }

            String name = options[index];

            boolean extra = askYesNo("Extra " + name + "?");

            Topping topping;

            // Create the correct topping object.
            if (category.equals("Meat")) {

                topping = new Meat(name, extra);

            } else if (category.equals("Cheese")) {

                topping = new Cheese(name, extra);

            } else {

                topping = new RegularTopping(
                        name, category, extra);
            }

            // Add the topping to the sandwich.
            sandwich.addTopping(topping);

            selected[index] = true;
        }
    }

    // ==========================
    // ADD DRINK
    // ==========================

    private Drink addDrink() {

        String size = chooseOption("Select drink size:",
                new String[]{"Small", "Medium", "Large"});

        String flavor = chooseOption("Select drink flavor:",
                new String[]{
                        "Cola",
                        "Lemonade",
                        "Orange",
                        "Water",
                        "Iced tea"
                });

        System.out.println("Drink added.");

        return new Drink(size, flavor);
    }

    // ==========================
    // ADD CHIPS
    // ==========================

    private Chips addChips() {

        String type = chooseOption("Select chips:",
                new String[]{
                        "Original",
                        "BBQ",
                        "Salt and vinegar",
                        "Sour cream and onion"
                });

        System.out.println("Chips added.");

        return new Chips(type);
    }

    // ==========================
    // CHECKOUT
    // ==========================

    private boolean checkout(Order order) {

        // Prevent customers from checking out an empty order.
        if (order.isEmpty()) {

            System.out.println(
                    "Please add at least one item before checkout.");

            return false;
        }

        // Display the order details.
        System.out.println("\n===== CHECKOUT =====");
        System.out.println(order.getOrderDetails());

        System.out.println("1) Confirm Order");
        System.out.println("0) Cancel Order");

        // Cancel the order.
        if (readChoice(0, 1) == 0) {

            System.out.println("Order canceled.");

            return true;
        }

        // Save the receipt after confirmation.
        try {

            Path receipt = receiptWriter.saveReceipt(order);

            System.out.println("Receipt saved: "
                    + receipt.toAbsolutePath());

            return true;

        } catch (IOException e) {

            System.out.println(
                    "Receipt could not be saved. Please try checkout again.");

            System.out.println(e.getMessage());

            return false;
        }
    }

    // ==========================
    // REUSABLE HELPER METHODS
    // ==========================

    // Display options and return the selected item.
    private String chooseOption(String prompt, String[] options) {

        System.out.println("\n" + prompt);

        printOptions(options);

        return options[readChoice(1, options.length) - 1];
    }

    // Print numbered options.
    private void printOptions(String[] options) {

        for (int i = 0; i < options.length; i++) {

            System.out.println((i + 1) + ") " + options[i]);
        }
    }

    // Validate numerical input.
    private int readChoice(int min, int max) {

        while (true) {

            System.out.print("Enter choice: ");

            try {

                int choice =
                        Integer.parseInt(scanner.nextLine().trim());

                if (choice >= min && choice <= max) {
                    return choice;
                }

            } catch (NumberFormatException e) {

                // Ask the user again if input is invalid.
            }

            System.out.println(
                    "Enter a number from " + min + " to " + max + ".");
        }
    }

    // Reusable yes or no question.
    private boolean askYesNo(String question) {

        while (true) {

            System.out.print(question + " (yes/no): ");

            String answer = scanner.nextLine().trim();

            if (answer.equalsIgnoreCase("yes")
                    || answer.equalsIgnoreCase("y")) {

                return true;

            } else if (answer.equalsIgnoreCase("no")
                    || answer.equalsIgnoreCase("n")) {

                return false;
            }

            System.out.println("Please enter yes or no.");
        }
    }
}