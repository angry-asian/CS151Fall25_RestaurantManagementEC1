package app;

import StorageUnits.Database;
import StorageUnits.Inventory;
import Users.Customer;
import Users.Manager;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import OrderSystem.OrderCheckout;

import Exceptions.ExceededCapacityException;


public class Main{
    public static void main(String[] args){
        Database db = new Database();
        Inventory inv = new Inventory(db.getCatalog());
        OrderCheckout oc = new OrderCheckout();

        Scanner sc = new Scanner(System.in);
        boolean sixseven = true;
        while(sixseven) {
            System.out.println("\n--- Restaurant Management System ---");
            System.out.println("Type 1 to Run App or type 'EXIT' to quit program.");
            System.out.print("Select: ");
            String choice = sc.nextLine().trim();
            if(choice.equals("1")) {
                System.out.println("\nStarting application UI\n");
                try {
                    UI.runUI(db, inv, oc);
                } 
                catch (ExceededCapacityException e) {
                    System.out.println("Exception: " + e.getMessage());
                }
                break;
            }
            else if(choice.equalsIgnoreCase("EXIT")) {
                System.out.println("\nGoodbye.\n");
                break;
            }
            else
            {
                System.out.println("Invalid choice. Please enter 1 or EXIT.");
            }
        sc.close();
        }
    }
}
