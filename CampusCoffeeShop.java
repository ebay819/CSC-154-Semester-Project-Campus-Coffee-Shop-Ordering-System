import java.util.ArrayList;
import java.util.Scanner;

public class CampusCoffeeShop {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        ArrayList<Order> orders = new ArrayList<>();
        ArrayList<MenuItem> menu = new ArrayList<>();

        // Starting menu items
        menu.add(new MenuItem("Coffee", 3.00));
        menu.add(new MenuItem("Latte", 4.00));
        menu.add(new MenuItem("Cappuccino", 4.50));
        menu.add(new MenuItem("Hot Chocolate", 3.50));

        int orderNumber = 1001;
        int choice = 0;

        while (choice != 5) {

            System.out.println("\n====================================");
            System.out.println(" CAMPUS COFFEE SHOP ORDERING SYSTEM");
            System.out.println("====================================");

            System.out.println("\n1. Student - Place an Order");
            System.out.println("2. Student - Check Order Status");
            System.out.println("3. Barista - Manage Orders");
            System.out.println("4. Manager - Manage Menu");
            System.out.println("5. Exit");

            choice = readInt(input, "\nEnter your choice: ");

            if (choice == 1) {
                orderNumber = placeOrder(input, menu, orders, orderNumber);

            } else if (choice == 2) {
                checkOrderStatus(input, orders);

            } else if (choice == 3) {
                baristaMenu(input, orders);

            } else if (choice == 4) {
                managerMenu(input, menu);

            } else if (choice == 5) {
                System.out.println("\nThank you for visiting!");

            } else {
                System.out.println("\nInvalid choice. Please try again.");
            }
        }

        input.close();
    }

    // STUDENT: PLACE AN ORDER
    public static int placeOrder(Scanner input,
            ArrayList<MenuItem> menu,
            ArrayList<Order> orders,
            int orderNumber) {

        ArrayList<MenuItem> availableItems = new ArrayList<>();

        System.out.println("\n========== DRINK MENU ==========");

        for (MenuItem item : menu) {
            if (item.available) {
                availableItems.add(item);
                System.out.printf("%d. %s - $%.2f%n",
                        availableItems.size(), item.name, item.price);
            }
        }

        if (availableItems.isEmpty()) {
            System.out.println("No drinks are currently available.");
            return orderNumber;
        }

        int drinkChoice = readInt(input, "\nChoose a drink: ");

        if (drinkChoice < 1 || drinkChoice > availableItems.size()) {
            System.out.println("Invalid drink selection.");
            return orderNumber;
        }

        MenuItem selectedDrink = availableItems.get(drinkChoice - 1);
        String drinkName = selectedDrink.name;
        double total = selectedDrink.price;

        System.out.println("\nChoose a size:");
        System.out.println("1. Small");
        System.out.println("2. Medium (+$0.50)");
        System.out.println("3. Large (+$1.00)");

        int sizeChoice = readInt(input, "Enter size choice: ");
        String size;
        double sizePrice;

        if (sizeChoice == 1) {
            size = "Small";
            sizePrice = 0.00;
        } else if (sizeChoice == 2) {
            size = "Medium";
            sizePrice = 0.50;
        } else if (sizeChoice == 3) {
            size = "Large";
            sizePrice = 1.00;
        } else {
            System.out.println("Invalid size selection.");
            return orderNumber;
        }

        System.out.println("\nChoose milk:");
        System.out.println("1. Regular");
        System.out.println("2. Oat");
        System.out.println("3. Almond");

        int milkChoice = readInt(input, "Enter milk choice: ");
        String milk;

        if (milkChoice == 1) {
            milk = "Regular";
        } else if (milkChoice == 2) {
            milk = "Oat";
        } else if (milkChoice == 3) {
            milk = "Almond";
        } else {
            System.out.println("Invalid milk selection.");
            return orderNumber;
        }

        total += sizePrice;

        Order newOrder = new Order(
                orderNumber, drinkName, size, milk, total);

        orders.add(newOrder);

        System.out.println("\n========== ORDER CONFIRMATION ==========");
        System.out.println("Order Number: " + orderNumber);
        System.out.println("Drink: " + drinkName);
        System.out.println("Size: " + size);
        System.out.println("Milk: " + milk);
        System.out.printf("Total: $%.2f%n", total);
        System.out.println("Status: Pending");

        return orderNumber + 1;
    }

    // STUDENT: CHECK ORDER STATUS
    public static void checkOrderStatus(
            Scanner input, ArrayList<Order> orders) {

        int searchNumber = readInt(input, "\nEnter your order number: ");

        for (Order order : orders) {
            if (order.orderNumber == searchNumber) {
                System.out.println("\nOrder Number: " + order.orderNumber);
                System.out.println("Drink: " + order.drinkName);
                System.out.println("Status: " + order.status);
                return;
            }
        }

        System.out.println("\nOrder number not found.");
    }

    // BARISTA MENU
    public static void baristaMenu(
            Scanner input, ArrayList<Order> orders) {

        int choice;

        do {
            System.out.println("\n========== BARISTA MENU ==========");
            System.out.println("1. View Order Queue");
            System.out.println("2. Update Order Status");
            System.out.println("3. Return to Main Menu");

            choice = readInt(input, "\nEnter your choice: ");

            if (choice == 1) {
                System.out.println("\n========== ORDER QUEUE ==========");

                if (orders.isEmpty()) {
                    System.out.println("There are no orders.");
                } else {
                    for (Order order : orders) {
                        System.out.println("\nOrder Number: " + order.orderNumber);
                        System.out.println("Drink: " + order.drinkName);
                        System.out.println("Size: " + order.size);
                        System.out.println("Milk: " + order.milk);
                        System.out.printf("Total: $%.2f%n", order.total);
                        System.out.println("Status: " + order.status);
                    }
                }

            } else if (choice == 2) {
                int searchNumber = readInt(input,
                        "\nEnter order number to update: ");

                Order foundOrder = null;

                for (Order order : orders) {
                    if (order.orderNumber == searchNumber) {
                        foundOrder = order;
                        break;
                    }
                }

                if (foundOrder == null) {
                    System.out.println("Order number not found.");
                } else {
                    System.out.println("\n1. Pending");
                    System.out.println("2. In Progress");
                    System.out.println("3. Done");

                    int statusChoice = readInt(input,
                            "Choose new status: ");

                    if (statusChoice == 1) {
                        foundOrder.updateStatus("Pending");
                    } else if (statusChoice == 2) {
                        foundOrder.updateStatus("In Progress");
                    } else if (statusChoice == 3) {
                        foundOrder.updateStatus("Done");
                    } else {
                        System.out.println("Invalid status selection.");
                        continue;
                    }

                    System.out.println("Order status updated.");
                }

            } else if (choice != 3) {
                System.out.println("Invalid choice.");
            }

        } while (choice != 3);
    }

    // MANAGER MENU
    public static void managerMenu(
            Scanner input, ArrayList<MenuItem> menu) {

        int choice;

        do {
            System.out.println("\n========== MANAGER MENU ==========");
            System.out.println("1. View Menu");
            System.out.println("2. Add Drink");
            System.out.println("3. Edit Drink");
            System.out.println("4. Remove Drink");
            System.out.println("5. Change Drink Availability");
            System.out.println("6. Return to Main Menu");

            choice = readInt(input, "\nEnter your choice: ");

            if (choice == 1) {
                displayMenu(menu);

            } else if (choice == 2) {
                input.nextLine();

                System.out.print("\nEnter new drink name: ");
                String name = input.nextLine();

                double price = readDouble(input, "Enter drink price: ");

                if (name.trim().isEmpty() || price < 0) {
                    System.out.println("Invalid drink name or price.");
                } else {
                    menu.add(new MenuItem(name, price));
                    System.out.println("New drink added successfully.");
                }

            } else if (choice == 3) {
                displayMenu(menu);

                int number = readInt(input,
                        "\nEnter the drink number to edit: ");

                if (number < 1 || number > menu.size()) {
                    System.out.println("Invalid drink number.");
                } else {
                    MenuItem item = menu.get(number - 1);

                    input.nextLine();
                    System.out.print("Enter new drink name: ");
                    String newName = input.nextLine();

                    double newPrice = readDouble(input,
                            "Enter new price: ");

                    if (newName.trim().isEmpty() || newPrice < 0) {
                        System.out.println("Invalid name or price.");
                    } else {
                        item.name = newName;
                        item.price = newPrice;
                        System.out.println("Drink updated successfully.");
                    }
                }

            } else if (choice == 4) {
                displayMenu(menu);

                int number = readInt(input,
                        "\nEnter the drink number to remove: ");

                if (number < 1 || number > menu.size()) {
                    System.out.println("Invalid drink number.");
                } else {
                    MenuItem removed = menu.remove(number - 1);
                    System.out.println(removed.name + " was removed.");
                }

            } else if (choice == 5) {
                displayMenu(menu);

                int number = readInt(input,
                        "\nEnter the drink number: ");

                if (number < 1 || number > menu.size()) {
                    System.out.println("Invalid drink number.");
                } else {
                    MenuItem item = menu.get(number - 1);
                    item.available = !item.available;

                    if (item.available) {
                        System.out.println(item.name + " is now available.");
                    } else {
                        System.out.println(item.name + " is now unavailable.");
                    }
                }

            } else if (choice != 6) {
                System.out.println("Invalid choice.");
            }

        } while (choice != 6);
    }

    // DISPLAY ALL MENU ITEMS
    public static void displayMenu(ArrayList<MenuItem> menu) {

        System.out.println("\n========== CURRENT MENU ==========");

        if (menu.isEmpty()) {
            System.out.println("There are no menu items.");
            return;
        }

        for (int i = 0; i < menu.size(); i++) {
            MenuItem item = menu.get(i);

            String availability = item.available
                    ? "Available" : "Unavailable";

            System.out.printf("%d. %s - $%.2f (%s)%n",
                    i + 1, item.name, item.price, availability);
        }
    }

    // READ AN INTEGER
    public static int readInt(Scanner input, String message) {
        while (true) {
            System.out.print(message);

            try {
                return Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    // READ A DECIMAL NUMBER
    public static double readDouble(Scanner input, String message) {
        while (true) {
            System.out.print(message);

            try {
                return Double.parseDouble(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid price.");
            }
        }
    }
}
