package app;

import StorageUnits.Database;
import StorageUnits.ExceededCapacityException;
import StorageUnits.Inventory;
import Users.Customer;
import Users.Manager;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Main{
    public static void main(String[] args){

        Inventory inv = new Inventory();
        Database db = new Database();

        // pre loading some inventory and users

        inv.increaseStock("Pizza",10);
        inv.increaseStock("PBJ",8);
        inv.increaseStock("Steak",5);
        inv.increaseStock("Salad", 6);


        //List<Customer> customers = new ArrayList<>();
        //customers.add(new Customer("Nam Nguyen",  "999-999-9999",3));
        //customers.add(new Customer("John D",      "111-111-1111", 4));
        //customers.add(new Customer("Lisa R",  "222-222-2222",6));
        //Manager manager = new Manager("Admin", "000-000-0000", 1234);



        Scanner sc = new Scanner(System.in);
        boolean loop = true;
        while(loop) {
            System.out.println("1. Run App, 2. Run Unit Test, or type 'EXIT' to quit program.");
            System.out.print("Select: ");
            String choice = sc.nextLine().trim();
            if(choice.equals("1")) {
                System.out.println();
                System.out.println("Starting application UI");
                System.out.println();
                try {
                    UI.runUI(db, inv);
                } 
                catch (ExceededCapacityException e) {
                    System.out.println("Exception: " + e.getMessage());
                }
                break;
            }
            else if(choice.equals("2")) {
                System.out.println();
                System.out.println("Running unit tests...");
                System.out.println();
                UnitTest.runTests();
                break;
            }
            else if(choice.equalsIgnoreCase("EXIT")) {
                System.out.println();
                System.out.println("Goodbye.");
                System.out.println();
                break;
            }
            else
            {
                System.out.println("Invalid choice. Please enter 1, 2, or EXIT.");
            }
        sc.close();
        }
    }
}
