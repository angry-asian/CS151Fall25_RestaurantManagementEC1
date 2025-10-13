package app;

import Exceptions.ExceededCapacityException;
import OrderSystem.OrderCheckout;
import StorageUnits.Database;
import StorageUnits.Inventory;

public class Main {

    public static void main(String[] args) {
        Database db = new Database();
        Inventory inv = new Inventory(db.getCatalog());
        OrderCheckout oc = new OrderCheckout();
        try {
            UI.runUI(db, inv, oc);
        } catch (ExceededCapacityException e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}
