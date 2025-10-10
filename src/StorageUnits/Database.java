package StorageUnits;

import OrderSystem.Order;
import Users.Customer;
import Users.Manager;
import java.util.HashMap;
import java.util.Map;

public class Database implements Storage {
    private static Map<String, Manager> admins = new HashMap<>();
    private static Map<String, Customer> customers = new HashMap<>();
    private static Map<String, Order> orders = new HashMap<>();

    // @Override
    // public void displayStorageInfo() {
    //     // implement
    // }
    // private void initializeUsers(){
    //     // admins.put("admin1", new Admin("admin1", "password"));
    //     // customers.put("exist", new Customer("exist"));
    // }
    // private void clearCustomers(){
    //     // implement
    // }
    // private void clearAdmins(){
    //     // implement
    // }
    // private void updateRevenue(){
    //     // implement
    // }
}
