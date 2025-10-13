package app;

import Exceptions.ExceededCapacityException;
import OrderSystem.Order;
import OrderSystem.OrderCheckout;
import StorageUnits.Database;
import StorageUnits.FoodItem;
import StorageUnits.Inventory;
import Users.Customer;
import Users.Manager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;
import java.util.TreeSet;

public abstract class UI {

    private static boolean running = true;

    public static void runUI(Database db, Inventory inv, OrderCheckout oc) throws ExceededCapacityException {
        TreeSet<FoodItem> catalog = db.getCatalog();
        Scanner sc = new Scanner(System.in);
        running = true;
        String msg = " ";

        if (oc == null) {
            oc = new OrderCheckout();
        }

        while (running) {
            System.out.println("\n=== Restaurant ===");
            System.out.println("Please select what type of user you are:");
            System.out.println("[1] Customer");
            System.out.println("[2] Employee");
            System.out.println("[EXIT]");
            System.out.println(msg);
            System.out.print("Select an option: ");

            String input = sc.nextLine().trim();
            msg = "";

            switch (input) {
                case "1":
                    customerUser(sc, db, inv, catalog, oc);
                    break;
                case "2":
                    managerUser(sc, db, inv, oc, catalog);
                    break;
                case "EXIT":
                    running = false;
                    break;
                default:
                    msg = "Unknown: " + input;
            }
            System.out.println();
        }

        System.out.println("\nGoodbye!");
        sc.close();
    }

    // CUSTOMER 
    private static void customerUser(Scanner sc, Database db, Inventory inv, TreeSet<FoodItem> catalog, OrderCheckout oc) throws ExceededCapacityException {
        String exitCheckString;
        boolean inCustomerUser = true;

        while (inCustomerUser && running) {
            System.out.println();
            System.out.println("\n--- Customer ---");
            System.out.println("[1] New Customer");
            System.out.println("[2] Returning Customer");
            System.out.println("[b] Back");
            System.out.println("[EXIT]\n");
            System.out.print("Choose an option: ");

            String input = sc.nextLine().trim();
            Customer cust = null;

            if (input.equals("1")) {

                System.out.println("\n\n==== Account Register ===\n");
                System.out.print("Enter your name: ");
                String name = sc.nextLine().trim();
                if (exitTyped(name)) {
                    return;
                }

                System.out.print("Enter your phone number: (###-###-####) ");
                String phone = sc.nextLine().trim();

                if (exitTyped(phone)) {
                    return;
                }
                if (!isValidPhoneFormat(phone)) {
                    System.out.println("Phone must be in format ###-###-####");
                    continue;
                }
                if (db.getCustByPhone(phone) != null) {
                    System.out.println("Customer already exists");
                    continue;
                }

                Customer newCustomer = new Customer(name, phone);

                try {
                    db.addCustomer(newCustomer);
                } catch (ExceededCapacityException e) {
                    System.out.println("Cannot add customer: database at maximum capacity.");
                    break;
                }
                cust = newCustomer;
                System.out.println("\n\n" + cust.welcomeMessage());

            } else if (input.equals("2")) {
                System.out.println("Enter your phone number: (###-###-####)");
                String phone = sc.nextLine().trim();
                if (exitTyped(phone)) {
                    return;
                }
                if (!isValidPhoneFormat(phone)) {
                    System.out.println("Phone must be in format ###-###-####");
                    continue;
                }
                cust = db.getCustByPhone(phone);
                if (cust != null) {
                    System.out.println("\n" + cust.welcomeMessage());
                } else {
                    System.out.println("No customer found with that entered phone number");
                    continue;
                }

            } else if (input.equalsIgnoreCase("b")) {
                inCustomerUser = false;
                continue;

            } else if (input.equals("EXIT")) {
                running = false;
                return;

            } else {
                System.out.println("Unknown option: " + input);
                continue;
            }

            boolean inSession = true;
            while (inSession && running) {
                System.out.println();
                System.out.println("1) View menu");
                System.out.println("2) View Cart");
                System.out.println("3) Placing the order");
                System.out.println("4) Delete Account");
                System.out.println("b) Back");
                System.out.println("EXIT\n");
                System.out.print("Choose an option: ");

                String choice = sc.nextLine().trim();
                switch (choice) {
                    case "1": {
                        List<FoodItem> items = new ArrayList<>(db.getCatalog());
                        if (items.isEmpty()) {
                            System.out.println("Menu is empty.");
                            break;
                        }

                        System.out.println("\n----- Restaurant menu -----");
                        System.out.printf("%-4s %-27s | %-6s | %-5s%n", "#", "Item", "Price", "Stock");
                        System.out.println("-----------------------------------------------");
                        for (int i = 0; i < items.size(); i++) {
                            FoodItem f = items.get(i);
                            int stock = inv.getStock(f.getName());
                            System.out.printf("%-4d %-27s | $%-5.2f | %-5d%n",
                                    (i + 1), f.getName(), f.getPrice(), stock);
                        }
                        System.out.println("\nType [b] to back");
                        System.out.print("\n\nEnter the item # to add to your cart: ");
                        exitCheckString = sc.nextLine().trim();
                        if (exitTyped(exitCheckString)) {
                            return;
                        }
                        if (exitCheckString.equals("b")) {
                            break;
                        }
                        int index;
                        try {
                            index = Integer.parseInt(exitCheckString);
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid number.");
                            break;
                        }
                        if (index < 1 || index > items.size()) {
                            System.out.println("Invalid selection.");
                            break;
                        }

                        FoodItem selected = items.get(index - 1);

                        System.out.print("Enter quantity: ");
                        exitCheckString = sc.nextLine().trim();
                        if (exitTyped(exitCheckString)) {
                            return;
                        }
                        int quantity;
                        try {
                            quantity = Integer.parseInt(exitCheckString);
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid quantity.");
                            break;
                        }
                        if (quantity < 1) {
                            System.out.println("Quantity must be at least 1.");
                            break;
                        }

                        int available = inv.getStock(selected.getName());
                        if (available < quantity) {
                            System.out.println("Oops, currently stock is over for " + selected.getName());
                            break;
                        }

                        oc.addToOrder(selected, quantity);
                        System.out.println("Added to cart: " + selected.getName().trim() + " x" + quantity + "\n\n");
                        break;
                    }

                    case "2": {
                        if (oc.getOrderItems().isEmpty()) {
                            System.out.println("Your cart is empty.");
                        } else {
                            System.out.println("\n--- Your Cart ---");
                            System.out.printf("%-4s %-27s | %-8s | %-6s%n", "#", "Item", "Quantity", "Price");
                            System.out.println("-----------------------------------------------");

                            List<Entry<FoodItem, Integer>> cartEntries = new ArrayList<>(oc.getOrderItems().entrySet());
                            double subtotal = 0.0;

                            for (int i = 0; i < cartEntries.size(); i++) {
                                Entry<FoodItem, Integer> entry = cartEntries.get(i);
                                FoodItem f = entry.getKey();
                                int qty = entry.getValue();
                                double lineTotal = f.getPrice() * qty;
                                subtotal += lineTotal;
                                System.out.printf("%-4d %-27s | %-8d | $%-5.2f%n", (i + 1), f.getName(), qty, lineTotal);
                            }

                            System.out.printf("\nSubtotal: $%.2f%n", subtotal);
                            System.out.println("\nEnter [c] to clear cart, [r] to remove an item. [b] to go back.");
                            System.out.print("Option: ");
                            String cartChoice = sc.nextLine().trim();

                            switch (cartChoice) {
                                case "b":
                                    break;
                                case "c":
                                    cust.cancelAllOrder(oc);
                                    System.out.println("Cart cleared.");
                                    break;
                                case "r": {
                                    if (cartEntries.isEmpty()) {
                                        System.out.println("Your cart is empty.");
                                        break;
                                    }
                                    System.out.print("Enter item number to remove: ");
                                    String removeInput = sc.nextLine().trim();
                                    if (exitTyped(removeInput)) {
                                        return;
                                    }
                                    int removeIndex;
                                    try {
                                        removeIndex = Integer.parseInt(removeInput);
                                    } catch (NumberFormatException e) {
                                        System.out.println("Invalid selection.");
                                        break;
                                    }
                                    if (removeIndex < 1) {
                                        System.out.println("Invalid selection.");
                                        break;
                                    }
                                    FoodItem toRemove = cartEntries.get(removeIndex - 1).getKey();
                                    cust.cancelOrder(oc, toRemove);
                                    System.out.println(toRemove.getName() + " removed from cart.");
                                    break;
                                }
                                case "EXIT":
                                    running = false;
                                    return;
                                default:
                                    System.out.println("Unknown option: " + cartChoice);
                            }
                        }
                        break;
                    }

                    case "3": {
                        if (oc.getOrderItems().isEmpty()) {
                            System.out.println("Your cart is empty.");
                            break;
                        }

                        Map<FoodItem, Integer> toDecrement = new HashMap<>(oc.getOrderItems());
                        try {
                            cust.processOrder(inv, db, oc);
                            System.out.println("\n--- Receipt ---");
                            System.out.println(oc.buildReceipt());
                            for (Entry<FoodItem, Integer> e : toDecrement.entrySet()) {
                                inv.decreaseStock(e.getKey().getName(), e.getValue());
                            }
                            System.out.println("Order placed successfully!");
                            oc.getOrderItems().clear();
                        } catch (RuntimeException ex) {
                            System.out.println("Order placement failed: " + ex.getMessage());
                        }
                        break;
                    }

                    case "4": {
                        System.out.print("\nConfirm Account Deletion. Type 'y' to confirm: ");
                        String confirmation = sc.nextLine().trim();
                        exitCheckString = confirmation;
                        if (exitTyped(exitCheckString)) {
                            return;
                        }
                        if (confirmation.equalsIgnoreCase("y")) {
                            cust.deleteUser(db);
                            inSession = false;
                        }
                        break;
                    }

                    case "b":
                        inSession = false;
                        break;

                    case "EXIT":
                        running = false;
                        return;

                    default:
                        System.out.println("Unknown option: " + choice);
                }
            }
        }
    }

    // EMPLOYEE
    private static void managerUser(Scanner sc, Database db, Inventory inv, OrderCheckout oc, TreeSet<FoodItem> catalog) {
        boolean inManagerUser = true;
        boolean loggedIn = false;
        Manager manag = null;
        String exitCheckString;

        while (inManagerUser && running) {
            if (!loggedIn) {
                System.out.println();
                System.out.println("\n--- Employee ---");
                System.out.println("Please enter your Username:\n");
                System.out.println("Type [b] for Back, [EXIT] to quit \n");

                System.out.print("Username: ");
                String username = sc.nextLine().trim();
                exitCheckString = username;
                if (exitTyped(exitCheckString)) {
                    return;
                }
                if (username.equalsIgnoreCase("b")) {
                    inManagerUser = false;
                    continue;
                }

                manag = db.getManagerByUsername(username);
                if (manag == null) {
                    System.out.println("\nUsername unmatch!!!");
                    continue;
                }

                while (!loggedIn && running) {
                    System.out.print("PIN: ");
                    String pin = sc.nextLine().trim();

                    if (pin.equalsIgnoreCase("b")) {
                        inManagerUser = false;
                        break;
                    } else if (pin.equals("EXIT")) {
                        running = false;
                        return;
                    }

                    int pinVal;
                    try {
                        pinVal = Integer.parseInt(pin);
                    } catch (NumberFormatException e) {
                        System.out.println("PIN must be digits only.");
                        continue;
                    }

                    if (db.verifyManagerCredentials(manag.getUserName(), pinVal)) {
                        System.out.println("\n\n" + manag.welcomeMessage());
                        loggedIn = true;
                    } else {
                        System.out.println("Incorrect PIN. Please try again.");
                    }
                }

                if (!inManagerUser || !running) {
                    continue;
                }
            }

            System.out.println("=== Manager Page ===");
            System.out.println("\n[1] Edit/View Menu");
            System.out.println("[2] View Inventory");
            System.out.println("[3] Increase Inventory Stock");
            System.out.println("[4] View Orders");
            System.out.println("[5] Process Order");
            System.out.println("[6] View Database Info");
            System.out.println("[7] Delete Customer Profile");
            System.out.println("[8] Delete Manager Profile");
            System.out.println("[9] Create Manager Profile");
            System.out.println("[b] Back");
            System.out.println("[EXIT]\n");
            System.out.print("Option: ");

            String input = sc.nextLine().trim();
            if (exitTyped(input)) {
                return;
            }
            switch (input) {

                case "1": {
                    List<FoodItem> items = new ArrayList<>(db.getCatalog());
                    if (items.isEmpty()) {
                        System.out.println("Menu is empty.");
                        break;
                    }
                    System.out.println("\n----- Restaurant menu -----");
                    System.out.printf("%-4s %-27s | %-6s | %-5s%n", "#", "Item", "Price", "Stock");
                    System.out.println("-----------------------------------------------");
                    for (int i = 0; i < items.size(); i++) {
                        FoodItem f = items.get(i);
                        int stock = inv.getStock(f.getName());
                        System.out.printf("%-4d %-27s | $%-5.2f | %-5d%n",
                                (i + 1), f.getName(), f.getPrice(), stock);
                    }

                    System.out.println("Type [e] to edit price, [b] to back.");

                    String check = sc.nextLine().trim();
                    if (exitTyped(check)) {
                        return; 
                    }else if (check.equals("b")) {
                        break;
                    } else if (check.equals("e")) {
                        System.out.print("Enter item number to change price: ");
                        int index;
                        try {
                            index = Integer.parseInt(sc.nextLine().trim());
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid selection.");
                            break;
                        }
                        if (index < 1 || index > items.size()) {
                            System.out.println("Invalid selection.");
                            break;
                        }

                        FoodItem selected = items.get(index - 1);

                        System.out.print("Enter new price: ");
                        String priceCheck = sc.nextLine().trim();
                        if (exitTyped(priceCheck)) {
                            return;
                        }
                        double newPrice;
                        try {
                            newPrice = Double.parseDouble(priceCheck);
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid price.");
                            break;
                        }
                        if (newPrice < 0) {
                            System.out.println("Price must be >= 0.");
                            break;
                        }

                        try {
                            db.updateItemPrice(selected.getName(), newPrice);
                            System.out.println("\n\nUpdated price for " + selected.getName() + " to [ $" + newPrice + " ]\n\n");
                        } catch (Exception e) {
                            System.out.println("Update failed: " + e.getMessage());
                        }

                    }
                    break;
                }

                case "2": {
                    System.out.println();
                    inv.displayStorageInfo();
                    break;
                }

                case "3": {
                    List<FoodItem> items = new ArrayList<>(db.getCatalog());
                    if (items.isEmpty()) {
                        System.out.println("Menu is empty.");
                        break;
                    }

                    System.out.println("\n----- Restaurant menu -----");
                    System.out.printf("%-4s %-27s | %-6s | %-5s%n", "#", "Item", "Price", "Stock");
                    System.out.println("-----------------------------------------------");
                    for (int i = 0; i < items.size(); i++) {
                        FoodItem f = items.get(i);
                        int stock = inv.getStock(f.getName());
                        System.out.printf("%-4d %-27s | $%-5.2f | %-5d%n", (i + 1), f.getName(), f.getPrice(), stock);
                    }

                    System.out.print("Enter item number to restock: ");
                    String check = sc.nextLine().trim();
                    if (exitTyped(check)) {
                        return;
                    }
                    int index;
                    try {
                        index = Integer.parseInt(check);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid selection.");
                        break;
                    }
                    if (index < 1 || index > items.size()) {
                        System.out.println("Invalid selection.");
                        break;
                    }

                    FoodItem selected = items.get(index - 1);

                    System.out.print("How many to add? ");
                    int amount;
                    try {
                        amount = Integer.parseInt(sc.nextLine().trim());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid amount.");
                        break;
                    }
                    if (amount < 1) {
                        System.out.println("Amount must be >= 1.");
                        break;
                    }

                    inv.increaseStock(selected.getName(), amount);
                    System.out.println("Restocked " + amount + " of " + selected.getName());
                    inv.displayStorageInfo();
                    break;
                }

                case "4": {
                    var all = db.getAllOrders();
                    if (all == null || all.isEmpty()) {
                        System.out.println("No orders yet.");
                        break;
                    }
                    System.out.println("\n--- Orders ---");
                    for (Entry<Integer, Order> e : all.entrySet()) {
                        Order o = e.getValue();
                        System.out.println(o);
                    }
                    break;
                }

                case "5": {
                    Map<Integer, Order> all = db.getAllOrders();
                    if (all == null || all.isEmpty()) {
                        System.out.println("No orders to process.");
                        break;
                    }

                    List<Integer> ids = new ArrayList<>(all.keySet());
                    Collections.sort(ids);

                    System.out.println("\n--- Orders ---");
                    for (int id : ids) {
                        System.out.println("ID " + id + " -> " + all.get(id));
                    }

                    System.out.print("Enter Order ID to select (or [b] back): ");
                    String check = sc.nextLine().trim();
                    if (check.equalsIgnoreCase("b")) {
                        break;
                    }
                    if (exitTyped(check)) {
                        return;
                    }
                    int pick;
                    try {
                        pick = Integer.parseInt(check);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid number.");
                        break;
                    }
                    if (!all.containsKey(pick)) {
                        System.out.println("Order ID not found.");
                        break;
                    }

                    System.out.print("Choose action: [p] Complete (process)  [c] Cancel  [b] Back: ");
                    String act = sc.nextLine().trim();
                    if (exitTyped(act)) {
                        return;
                    }
                    if (act.equalsIgnoreCase("b")) {
                        break;
                    }

                    if ("p".equalsIgnoreCase(act)) {
                        manag.processOrder(inv, db, oc);
                    } else if ("c".equalsIgnoreCase(act)) {
                        boolean removed = db.removeOrder(pick);
                        if (removed) {
                            System.out.println("Order " + pick + " cancelled.");
                        } else {
                            System.out.println("Order not found.");
                        }
                    } else {
                        System.out.println("Invalid action.");
                    }
                    break;

                }
                case "6": {
                    db.displayStorageInfo();
                    System.out.println("\n\n");
                    break;
                }
                case "7": {
                    System.out.println("\n--- Delete Customer Profile ---");
                    System.out.println("List of Customers:");
                    for (Customer c : db.getAllCustomers().values()) {
                        System.out.println(" - " + c.getUserName() + " (" + c.getPhoneNumber() + ")");
                    }

                    System.out.println("\nType [c] to clear all, [b] to go back or");

                    System.out.print("Enter customer's phone number to delete: ");
                    String phone = sc.nextLine().trim();

                    if (phone.equals("b")) {
                        break;
                    }

                    if (phone.equals("c")) {
                        db.clearCustomer();
                        break;
                    } else if (exitTyped(phone)) {
                        return;
                    }
                    if (!isValidPhoneFormat(phone)) {
                        System.out.println("Phone must be in format ###-###-####");
                        break;
                    }

                    Customer cust = db.getCustByPhone(phone);
                    if (cust == null) {
                        System.out.println("No customer found with that phone number.");
                        break;
                    }
                    System.out.println("Confirm deletion of customer " + cust.getUserName() + ". Type 'y' to confirm: ");
                    String confirmation = sc.nextLine().trim();
                    if (exitTyped(confirmation)) {
                        return;
                    }
                    if (confirmation.equalsIgnoreCase("y")) {
                        cust.deleteUser(db);
                        System.out.println("Customer profile deleted.");
                    } else {
                        System.out.println("Deletion cancelled.");
                    }
                    break;
                }
                case "8": {
                    System.out.print("\nConfirm Account Deletion. Type 'y' to confirm: ");
                    String confirmation = sc.nextLine().trim();
                    exitCheckString = confirmation;
                    if (exitTyped(exitCheckString)) {
                        return;
                    }
                    if (confirmation.equalsIgnoreCase("y")) {
                        manag.deleteUser(db);
                        inManagerUser = false;
                    }
                    break;
                }
                case "9": {
                    System.out.println("\n\n==== Account Register ===\n");
                    System.out.print("Enter new username name: ");
                    String userName = sc.nextLine().trim();
                    if (exitTyped(userName)) {
                        return;
                    }
                    if (userName.isEmpty()) {
                        System.out.println("Username cannot be empty.");
                        break;
                    }
                    if (db.getManagerByUsername(userName) != null) {
                        System.out.println("Manager already exists");
                        break;
                    }
                    System.out.print("Enter new PIN: ");
                    String stringPIN = sc.nextLine().trim();
                    if (exitTyped(stringPIN)) {
                        return;
                    }
                    int newPin;
                    try {
                        newPin = Integer.parseInt(stringPIN);
                    } catch (NumberFormatException e) {
                        System.out.println("PIN must be digits only.");
                        break;
                    }
                    Manager newManager = new Manager(userName, newPin);
                    try {
                        db.addManager(newManager.getUserName(), newManager);
                    } catch (ExceededCapacityException e) {
                        System.out.println("Cannot add manager: database at maximum capacity.");
                        break;
                    }
                    manag = newManager;
                    System.out.println("\n\n" + manag.welcomeMessage());
                    break;
                }

                case "b":
                    inManagerUser = false;
                    break;
                case "EXIT":
                    running = false;
                    return;
                default:
                    System.out.println("Unknown option: " + input);

            }
        }
    }

    private static boolean exitTyped(String s) {
        if ("EXIT".equals(s)) {
            running = false;
            return true;
        }
        return false;
    }

    private static boolean isValidPhoneFormat(String phone) {
        if (phone == null) {
            return false;
        }
        phone = phone.trim();
        if (phone.length() != 12) {
            return false;
        }
        if (phone.charAt(3) != '-' || phone.charAt(7) != '-') {
            return false;
        }
        // check digit groups
        for (int i = 0; i < 12; i++) {
            if (i == 3 || i == 7) {
                continue;
            }
            if (!Character.isDigit(phone.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}
