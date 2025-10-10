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
            System.out.println("Please enter your Pin:\n");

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
                else {
                    System.out.println("Incorrect Pin. Please try again.");
                    pin = sc.nextLine();
                }
            }
            System.out.println("1) View Menu\n 2) Change Menu\n b) Back");
        }
    }
}