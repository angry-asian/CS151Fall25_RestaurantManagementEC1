package StorageUnits;

import OrderSystem.Order;
import Users.Customer;
import Users.Manager;
import java.util.HashMap;
import java.util.Map;

public class Database implements Storage {
    private static Map<String, Manager> managers = new HashMap<>();
    private static Map<String, Customer> customers = new HashMap<>();
    private static Map<String, Order> orders = new HashMap<>();

    @Override
    public void displayStorageInfo() {
        System.out.println("Managers: " + managers.size());
        System.out.println("Customers: " + customers.size());
        System.out.println("Orders: " + orders.size());
    }
    private void initializeUsers(){
        managers.put("admin1", new Manager("admin1", 1234));
        customers.put("exist", new Customer("exist"));
    }
    private void clearCustomers(){
        // implement
    }
    private void clearAdmins(){
        //implement
    }
    private void updateRevenue(){
        // implement
    }
}
