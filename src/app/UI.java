package app;
import Users.Customer;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import StorageUnits.Database;
import StorageUnits.Inventory;
import Users.Customer;
import Users.Manager;
import OrderSystem.Order;
import OrderSystem.OrderCheckout;

public abstract class UI {

    private static boolean running = true;
    private static List<Customer> customers = new ArrayList<>();

    public static void runUI(Database db, Inventory inv) {
        Scanner sc = new Scanner(System.in);
        running = true;
        String msg = " ";

        Map<String, Double> catalog = new HashMap<>();
        catalog.put("Pizza", 12.99);
        catalog.put("PBJ", 5.99);
        catalog.put("Steak", 18.50);
        catalog.put("Salad", 7.25);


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
                    employeeUser(sc);
                    break;
                case "EXIT": 
                case "exit":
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



    
    private static void customerUser(Scanner sc, Database db, Inventory inv, Map<String, Double> catalog) {
            boolean inCustomerUser = true;
            while (inCustomerUser && running) {
                System.out.println();
                System.out.println("--- Customer ---");
                System.out.println("1) New Customer");
                System.out.println("2) Returning Customer");
                System.out.println("EXIT");
                System.out.print("Choose an option: ");

                String input = sc.nextLine();
                if(input.equals("1")) {
                    System.out.println("Creating new customer profile\n");
                    try {
                        System.out.print("Enter your name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter your phone number: ");
                        String phone = sc.nextLine();

                        Customer newCustomer = new Customer(name, phone);
                        customers.add(newCustomer);

                        System.out.println("\n" + newCustomer.welcomeMessage());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input. Please enter a valid number.");
                    }
                } 

                else if(input.equals("2")) {
                    System.out.println("Enter your phone number:");
                    
                    String phone = sc.nextLine();
                    Iterator<Customer> it = customers.iterator();
                    boolean found = false;
                    while(it.hasNext()) {
                        Customer c = it.next();
                        if(c.getPhoneNumber().equals(phone)) {
                            System.out.println("\n\n" + c.welcomeMessage());
                            found = true;
                            break;
                        }
                    }
                    if(!found) {
                        System.out.println("No customer found with that phone number.");
                        break;
                    }
                }   

                else if (input.equals("EXIT")) {
                    running = false;
                    return;
                } 

                else {
                    System.out.println("Unknown option: " + input);
                    continue;
                }


                System.out.println("1) View menu"); 
                System.out.println("2) Place order");
                System.out.println("3) Place reservation");
                System.out.println("b) Back");
                System.out.println("EXIT");
                System.out.print("Choose an option: ");

                input = sc.nextLine();
                switch (input) {
                    case "1": System.out.println("Showing restaurant menu..."); break;
                    case "2": System.out.println("Order placed successfully!"); break;
                    case "3": System.out.println("Reservation placed successfully"); break;
                    case "b": inCustomerUser = false; break;
                    case "EXIT": running = false; return;
                    default: System.out.println("Unknown option: " + input);
                }
            }
        }




    private static void employeeUser(Scanner sc) {
        boolean inEmployeeUser = true;
        while (inEmployeeUser) {
            System.out.println();
            System.out.println("--- Employee ---");
            System.out.println("Please enter your Pin:\n");
            System.out.println("Type 'b' for Back");
            System.out.println("Type 'EXIT' to quit");

            String pin = sc.nextLine();

            boolean Login = false;

            while (!Login) {
                if (pin.equals("1234")) {
                    Login = true;
                    System.out.println("Welcome, Admin!");
                } 
                else if (pin.equals("EXIT")) {
                    running = false;
                    return;
                }
                else if (pin.equals("b")) {
                    return;
                }

                else {
                    System.out.println("Incorrect Pin. Please try again.");
                    pin = sc.nextLine();
                }
            }
            System.out.println("1) View Menu\n 2) Change Menu\n b) Back");

            String input = sc.nextLine();

            switch (input.trim()) {
                case "1": System.out.println("Showing restaurant menu..."); break; //Example
                case "2": System.out.println("Changing restaurant menu..."); break;
                case "EXIT": running = false; return;
                default: System.out.println("Unknown option: " + input);
            }
        }
    }
}
