package app;

import Exceptions.ExceededCapacityException;
import OrderSystem.OrderCheckout;
import StorageUnits.Database;
import StorageUnits.FoodItem;
import StorageUnits.Inventory;
import Users.Customer;
import Users.Manager;
import java.util.Scanner;
import java.util.TreeSet;

public abstract class UI {

    private static boolean running = true;

    private static void menuDisplay(Inventory inv, TreeSet<FoodItem> catalog){
        System.out.println("\n----- Restaurant menu -----");
        System.out.printf("%-10s | %-6s | %-5s\n","Item", "Price", "Stock");
        System.out.println("----------------------------");
        for(FoodItem itemVal: catalog)
        {
            double price = itemVal.getPrice();
            int stock = inv.getStock(itemVal.getName());
            System.out.printf("%-10s | $%-5.2f | %-5d\n",itemVal.getName(),price,stock);
        }
        System.out.println();
    }

    public static int promptNumber(String message, Scanner sc){
        boolean invalidNum = true;
        int num = -1;
        while(invalidNum){
            System.out.println(message);
            String input = sc.nextLine();
            try{
                num = Integer.parseInt(message);

                if(num >= 0){
                    invalidNum = false;
                }
                else{
                    System.out.println("Negative numbers are not accepted.");
                }
            }
            catch(NumberFormatException e){
                System.out.println("Input entered is not a number.");
            }
        }
        return num;
    }

    public static void runUI(Database db, Inventory inv, OrderCheckout oc) throws ExceededCapacityException {
        TreeSet<FoodItem> catalog = db.getCatalog();
        Scanner sc = new Scanner(System.in);
        running = true;
        String msg = " ";

        while (running) {
            System.out.println("=== Restaurant ===");
            System.out.println("Please select what type of user you are:");
            System.out.println("1) Customer");
            System.out.println("2) Employee");
            System.out.println("Please type EXIT to quit");
            System.out.println();
            System.out.println(msg);
            System.out.print("Select an option: ");

            String input = sc.nextLine().trim();
            msg = "";

            switch (input.trim()) {
                case "1":
                    customerUser(sc, db, inv, catalog);
                    break;
                case "2":
                    employeeUser(sc, db, inv, catalog);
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

    private static void customerUser(Scanner sc, Database db, Inventory inv, TreeSet<FoodItem> catalog) throws ExceededCapacityException {
        boolean inCustomerUser = true;
        while (inCustomerUser && running) {
            System.out.println();
            System.out.println("--- Customer ---");
            System.out.println("1) New Customer");
            System.out.println("2) Returning Customer");
            System.out.println("Type 'EXIT' to quit\n");
            System.out.print("Choose an option: ");

            String input = sc.nextLine();
            if (input.equals("1")) {
                System.out.println("Creating new customer profile\n");
                try {
                    System.out.print("Enter your name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter your phone number: (###-###-####): ");
                    String phone = sc.nextLine();

                    if (name == "EXIT" || phone == "EXIT") 
                    {
                       running = false;
                       return; 
                    }

                    else if (db.getCustByPhone(phone) != null)
                    {
                        System.out.println("Customer already exists");
                        continue;
                    }

                    Customer newCustomer = new Customer(name, phone);
                    db.addCustomer(newCustomer);

                    System.out.println("\n" + newCustomer.welcomeMessage());

                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a valid number.");
                }
            } 
            else if (input.equals("2")) {
                System.out.println("Enter your phone number:");

                String phone = sc.nextLine();
                Customer cust = db.getCustByPhone(phone); //here it does a lookup from Database
                if(cust!=null)
                {
                    System.out.println("\n" + cust.welcomeMessage());
                }
                else{
                    System.out.println("No customer found with that entered phone number");
                }
            }

            else if (input.equalsIgnoreCase("EXIT")) {
                running = false;
                return;
            } else {
                System.out.println("Unknown option: " + input);
                continue;
            }

            System.out.println("1) View menu");
            System.out.println("2) Place order");
            System.out.println("3) Delete Account");
            System.out.println("b) Back");
            System.out.println("EXIT");
            System.out.print("Choose an option: ");

            input = sc.nextLine();
            switch (input) {
                case "1":
                    menuDisplay(inv, catalog);
                    System.out.println("Enter the name of the item you want to order: " );
                    String item = sc.nextLine();

                    System.out.println("Enter quantity: ");
                    int quantity = Integer.parseInt(sc.nextLine());

                    if(inv.getStock(item)>=quantity)
                    {
                        inv.decreaseStock(item, quantity);
                        System.out.println("You order has been placed: " + quantity);
                        System.out.println("Hope you enjoy!!");
                    }
                    else{
                        System.out.println("Oops, currently stock is over for " + item);
                    }
                    break;

                case "2":
                    System.out.println("Order placed successfully!");
                    break;
                case "3":
                    System.out.println("\nConfirm Account Deletion. Type 'y' to confirm: ");
                    String confirmation = sc.nextLine();
                    if(confirmation.equals("y"))
                    {
                        System.out.println("Account deleted");
                    }
                case "b":
                    inCustomerUser = false;
                    break;
                case "EXIT":
                    running = false;
                    return;
                default:
                    System.out.println("Unknown option: " + input);
            }
        }
    }




    private static void employeeUser(Scanner sc, Database db, Inventory inv, TreeSet<FoodItem> catalog) throws ExceededCapacityException {
        boolean inEmployeeUser = true;
        boolean loggedIn = false;

        while (inEmployeeUser && running) {
            if (!loggedIn) {
                System.out.println();
                System.out.println("--- Employee ---");
                System.out.println("Please enter your Username:\n");
                System.out.println("Type 'b' for Back, 'EXIT' to quit \n");

                System.out.print("Username: ");
                String username = sc.nextLine().trim();

                if (username.equalsIgnoreCase("EXIT")) {
                    running = false;
                    return;
                }
                if (username.equalsIgnoreCase("b")) {
                    inEmployeeUser = false;
                    continue;
                }

                Manager user = db.getManagerByUsername(username);
                if (user == null) {
                    System.out.println("\nUsername unmatch!!!");
                    continue;
                }

                while (!loggedIn && running) {
                    System.out.print("PIN: ");
                    String pin = sc.nextLine().trim();

                    if (pin.equalsIgnoreCase("b")) {
                        inEmployeeUser = false;
                        break;
                    } else if (pin.equalsIgnoreCase("EXIT")) {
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

                    if (db.verifyManagerCredentials(username, pinVal)) {
                        System.out.println("\n" + user.welcomeMessage());
                        loggedIn = true;
                    } else {
                        System.out.println("Incorrect PIN. Please try again.");
                    }
                }

                if (!inEmployeeUser || !running) {
                    continue;
                }

                if (loggedIn) {
                    continue;
                }
            }

            System.out.println("1) View Menu   2) Change Menu    3) View Inventory   4) View Orders   b) Back    e) EXIT     Choose an option: ");
            System.out.print("Option: ");
            String input = sc.nextLine().trim();
            switch (input) {
                case "1":
                    menuDisplay(inv, catalog);
                    break;
                case "2":
                    System.out.println("Changing restaurant menu...");
                    break;
                case "3":
                    System.out.println("\n");
                    inv.displayStorageInfo();

                    boolean inInventory = true;
                    while (inInventory && running) {
                        System.out.println("\n1) Restock Inventory   b) Back   EXIT");
                        System.out.print("Choose an option: ");
                        String inventoryInput = sc.nextLine().trim();
                        switch (inventoryInput) {
                            case "1":
                                System.out.println("\nWhich item to restock?");
                                String item = sc.nextLine().trim();
                                System.out.println("\nHow many to add?");
                                String amtStr = sc.nextLine().trim();

                                int amount;
                                try {
                                    amount = Integer.parseInt(amtStr);
                                } catch (NumberFormatException e) {
                                    System.out.println("Invalid amount. Please enter a number.");
                                    continue;
                                }
                                inv.increaseStock(item, amount);
                                System.out.println("Restocked " + amount + " of " + item + "\n");
                                inv.displayStorageInfo();

                                break;
                            case "b":
                                inInventory = false;
                                break;
                            case "EXIT":
                                running = false;
                                return;
                            default:
                                System.out.println("Unknown option: " + inventoryInput);
                        }
                    }

                    break;
                case "4":
                    System.out.println("Viewing orders...");
                    break;
                case "b":
                    inEmployeeUser = false;
                    break;
                case "e":
                case "EXIT":
                    running = false;
                    return;
                default:
                    System.out.println("Unknown option: " + input);
            }
        }
    }

}
