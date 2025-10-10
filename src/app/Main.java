package app;

import StorageUnits.Database;
import StorageUnits.Inventory;
import Users.Customer;
import Users.Manager;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Main {
    Inventory inv = new Inventory();
    Database db = new Database();
    public static void main(String[] args){



        //List<Customer> customers = new ArrayList<>();
        //customers.add(new Customer("Nam Nguyen",  "999-999-9999",3));
        //customers.add(new Customer("John D",      "111-111-1111", 4));
        //customers.add(new Customer("Lisa R",  "222-222-2222",6));
        //Manager manager = new Manager("Admin", "000-000-0000", 1234);



        Scanner sc = new Scanner(System.in);
        boolean bomboclat = true;
        while(bomboclat) {
            System.out.println("1. Run App, 2. Run Unit Test, or type 'EXIT' to quit program.");
            System.out.print("Select: ");
            String choice = sc.nextLine().trim();
            if(choice.equals("1")) {
                System.out.println();
                System.out.println("Starting application UI");
                System.out.println();
                UI.runUI(customers);
                break;
            }
            if(choice.equals("2")) {
                System.out.println();
                System.out.println("Running unit tests...");
                System.out.println();
                UnitTest.runTests();
                break;
            }
            if(choice.equals("EXIT")) {
                System.out.println();
                System.out.println("Goodbye.");
                System.out.println();
                break;
            }
            System.out.println("Invalid choice. Please enter 1, 2, or EXIT.");
        }
        sc.close();
    }
}
