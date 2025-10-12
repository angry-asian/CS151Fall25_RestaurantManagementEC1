package app;

import StorageUnits.Database;
import StorageUnits.Inventory;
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
            System.out.println("\n--- Restaurant Management  ---");
            System.out.println("\n---  Food Ordering System  ---");
            try {
                UI.runUI(db, inv, oc);
            } 
            catch (ExceededCapacityException e) {
                System.out.println("Exception: " + e.getMessage());
            }
            sixseven = false;
        }
        sc.close();
    }
}
