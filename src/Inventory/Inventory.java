package Inventory;

import java.util.HashMap;
import java.util.Map;

import OrderSystem.Order;
import Products.Food;
import Users.Customer;
import Users.Admin;

public final class Inventory {
    private static Map<String, Integer> stock = new HashMap<>();
    private static Map<String, Admin> admins = new HashMap<>();
    private static Map<String, Customer> customers = new HashMap<>();
    private static Map<String, Order> orders = new HashMap<>();

    public Inventory() {
        stock.put("PBJ", 0);
        stock.put("Pizza", 0);
        stock.put("Steak", 0);
        stock.put("Salad", 0);
    }
    public static void initialize(){
        // admins.put("admin1", new Admin("admin1", "password"));
        // customers.put("exist", new Customer("exist"));
    }

    public void displayMenu(){
        
    }
}
