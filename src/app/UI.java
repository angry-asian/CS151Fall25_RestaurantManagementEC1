package app;
import java.util.Scanner;

public abstract class UI {

    private static boolean running = true;

    public static void runUI() {
        Scanner sc = new Scanner(System.in);
        String msg = " ";

        while (running) {
            System.out.println("=== Restaurant ===");
            System.out.println("Please select what type of user you are:");
            System.out.println("1) Customer");
            System.out.println("2) Employee");
            System.out.println("EXIT");
            System.out.println();
            System.out.println(msg);
            System.out.print("Select an option: ");

            String input = sc.nextLine(); 
            
            switch (input.trim()) {
                case "1":
                    customerUser(sc);
                    break;
                case "2":
                    employeeUser(sc);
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

    private static void customerUser(Scanner sc) {
            boolean inCustomerUser = true;
            while (inCustomerUser && running) {
                System.out.println();
                System.out.println("--- Customer ---");
                System.out.println("1) View menu");
                System.out.println("2) Place order");
                System.out.println("3) Place reservation");
                System.out.println("b) Back");
                System.out.println("EXIT");
                System.out.print("Choose an option: ");

                String input = sc.nextLine();

                switch (input.trim()) {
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
            System.out.println("Please select what type of employee you are:");
            System.out.println("1) Server");
            System.out.println("2) Manager");
            System.out.println("b) Back");
            System.out.println("EXIT");
            System.out.print("Choose an option: ");

            String input = sc.nextLine();

            switch (input.trim()) {
                case "1": System.out.println("Welcome, Server"); break;
                case "2": System.out.println("Welcome, Manager"); break;
                case "b": case "B": inEmployeeUser = false; break;
                case "EXIT": running = false; return;
                default: System.out.println("Unknown option: " + input);
            }
        }

    }
}