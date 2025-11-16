import java.util.InputMismatchException;
import java.util.Scanner;

public class RestaurantSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MenuDAO menuDAO = new MenuDAO();
        UserDAO userDAO = new UserDAO();

        System.out.println("=== Welcome to Java Restaurant ===");
        System.out.print("Username: ");
        String username = sc.nextLine().trim();
        System.out.print("Password: ");
        String password = sc.nextLine().trim();

        String role = userDAO.login(username, password);
        if (role == null) {
            System.out.println("Invalid credentials. Exiting.");
            return;
        }

        System.out.println("Logged in as: " + role);
        int choice = -1;

        do {
            System.out.println("\n===== Main Menu =====");
            System.out.println("1. View Menu");
            if ("customer".equalsIgnoreCase(role)) {
                System.out.println("2. Place Order");
        
            if ("admin".equalsIgnoreCase(role)) {
                System.out.println("3. Admin Options");
            }
            System.out.println("4. Exit");

            try {
                System.out.print("Choose: ");
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            switch (choice) {
                case 1:
                    menuDAO.displayMenu();
                    break;

                case 2:
                    if ("customer".equalsIgnoreCase(role)) {
                        menuDAO.displayMenu();
                        System.out.print("Enter item id to order: ");
                        int id;
                        try {
                            id = Integer.parseInt(sc.nextLine().trim());
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid id.");
                            break;
                        }
                        if (menuDAO.exists(id)) {
                            System.out.println(
                                    "Order placed for item id: " + id + ". Thank you!");
                        } else {
                            System.out.println("Item id not found.");
                        }
                    } else {
                        System.out.println("Invalid option.");
                    }
                    break;

                case 3:
                    if ("admin".equalsIgnoreCase(role)) {
                        adminLoop(sc, menuDAO);
                    } else {
                        System.out.println("Invalid option.");
                    }
                    break;

                case 4:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 4);
    }

    private static void adminLoop(Scanner sc, MenuDAO menuDAO) {
        char adminChoice = '\0';
        do {
            System.out.println("\n--- Admin Options ---");
            System.out.println("a. Add Item");
            System.out.println("b. Remove Item");
            System.out.println("c. Update Item");
            System.out.println("d. Back to Main Menu");
            System.out.print("Choose: ");
            String input = sc.nextLine().trim();
            if (input.isEmpty())
                continue;
            adminChoice = input.charAt(0);

            switch (adminChoice) {
                case 'a':
                    System.out.print("Item name: ");
                    String name = sc.nextLine().trim();
                    System.out.print("Price (integer): ");
                    int price;
                    try {
                        price = Integer.parseInt(sc.nextLine().trim());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid price.");
                        break;
                    }
                    menuDAO.addItem(name, price);
                    break;

                case 'b':
                    System.out.print("Enter ID to remove: ");
                    int removeId;
                    try {
                        removeId = Integer.parseInt(sc.nextLine().trim());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid id.");
                        break;
                    }
                    menuDAO.removeItemById(removeId);
                    break;

                case 'c':
                    System.out.print("Enter ID to update: ");
                    int updateId;
                    try {
                        updateId = Integer.parseInt(sc.nextLine().trim());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid id.");
                        break;
                    }
                    if (!menuDAO.exists(updateId)) {
                        System.out.println("Item id not found.");
                        break;
                    }
                    System.out.print("New name: ");
                    String newName = sc.nextLine().trim();
                    System.out.print("New price: ");
                    int newPrice;
                    try {
                        newPrice = Integer.parseInt(sc.nextLine().trim());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid price.");
                        break;
                    }
                    menuDAO.updateItem(updateId, newName, newPrice);
                    break;

                case 'd':
                    System.out.println("Returning to main menu.");
                    break;

                default:
                    System.out.println("Invalid admin choice.");
            }
        } while (adminChoice != 'd');
    }
}
