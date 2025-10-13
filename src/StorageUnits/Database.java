package StorageUnits;

import Exceptions.ExceededCapacityException;
import Exceptions.InvalidValueException;
import Exceptions.MissingUserException;
import OrderSystem.Order;
import Users.Customer;
import Users.Manager;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.TreeSet;
import java.util.ArrayList;
import java.util.List;

public class Database implements Storage {

    private static Map<String, Manager> managers = new HashMap<>();
    private static Map<String, Customer> customers = new HashMap<>();
    private static Map<Integer, Order> orders = new HashMap<>();
    private static TreeSet<FoodItem> catalog = new TreeSet<FoodItem>();
    private static Map<Manager, Queue<Order>> completedOrders = new HashMap<>();
    private double totalRevenue = 0.0;

    public Database() {
        initializeCatalog();
        initializeUsers();
    }

    private void initializeUsers() {
        managers.put("johnd", new Manager("johnd", 12345));
        completedOrders.put(managers.get("johnd"), new LinkedList<>());
        customers.put("999-999-9999", new Customer("Example User", "999-999-9999", 3));
        customers.put("888-888-8888", new Customer("Another User", "888-888-8888", 5));
        customers.put("777-777-7777", new Customer("Third User", "777-777-7777", 2));
    }

    private void initializeCatalog() {
        catalog.add(new FoodItem("Pepperoni Pizza ", "Hand-tossed crust, mozzarella, pepperoni", 11.49));
        catalog.add(new FoodItem("House Salad with Mandarins", "Mixed greens, mandarin oranges, cucumbers, red onion, candied pecans, citrus vinaigrette", 8.49));
        catalog.add(new FoodItem("Cacio e Pepe ", "Spaghetti tossed with pecorino romano and cracked black pepper", 13.49));
        catalog.add(new FoodItem("Chocolate Lava Cake ", "Warm molten-center cake, cocoa dust, vanilla drizzle", 6.25));
        catalog.add(new FoodItem("Chicken Parmesan ", "Crispy breaded chicken, marinara, melted mozzarella, served with spaghetti", 15.49));
    }

    // Manager & Customer
    public void addManager(String idVal, Manager manag) throws ExceededCapacityException {
        if (managers.size() + 1 > Storage.MAXIMUM_CAPACITY) {
            throw new ExceededCapacityException("Cannot add more managers than the following amount: " + Storage.MAXIMUM_CAPACITY);
        } else {
            managers.put(idVal, manag);
            System.out.println("Added manager: " + manag.getUserName());
            completedOrders.put(manag, new LinkedList<>());
        }
    }

    public void addCustomer(Customer cust) throws ExceededCapacityException {
        if (customers.size() + 1 > Storage.MAXIMUM_CAPACITY) {
            throw new ExceededCapacityException("Cannot add more customers than the following amount: " + Storage.MAXIMUM_CAPACITY);
        } else {
            customers.put(cust.getPhoneNumber(), cust);
            System.out.println("Added customer: " + cust.getUserName());
        }
    }

    public boolean removeCustomerByPhone(String phone) throws MissingUserException {
        if (getCustByPhone(phone) == null) {
            throw new MissingUserException("No customer with phone: " + phone);
        }
        return customers.remove(phone) != null;
    }

    public boolean removeManagerByUsername(String username) throws MissingUserException {
        Manager m = getManagerByUsername(username);
        if (m == null) {
            throw new MissingUserException("No manager with username: " + username);
        }
        completedOrders.remove(m);
        return managers.remove(username) != null;
    }

    public Map<String, Customer> getAllCustomers() {
        return customers;
    }

    public Customer getCustByPhone(String phone) {
        return customers.get(phone);
    }

    public static int findCustPrevOrdersByPhone(String phone) {
        return customers.get(phone).getOrderCount();
    }

    public Manager getManagerByUsername(String username) {
        return managers.get(username);
    }

    public boolean verifyManagerCredentials(String username, int pin) {
        Manager m = managers.get(username);
        return m != null && m.verifyPIN(pin);
    }

    public void clearCustomer() {
        customers.clear();
        System.out.println("\nAll the customer are cleared from the database.");
    }

    public void addOrder(Order order) throws ExceededCapacityException {
        if (orders.size() + 1 > Storage.MAXIMUM_CAPACITY) {
            throw new ExceededCapacityException("Cannot add more customers than the following amount: " + Storage.MAXIMUM_CAPACITY);
        } else {
            orders.put(order.getOrderID(), order);
        }

    }

    public Map<Integer, Order> getAllOrders() {
        return orders;
    }

    public Order getMostRecentOrder() {
        if (orders.isEmpty()) {
            return null;
        }
        for (Order oVal : orders.values()) {
            return oVal;

        }
        return null;
    }

    public boolean removeOrder(int orderId) {
        Order o = orders.remove(orderId);
        return (o != null);
    }

    // Catalog
    public TreeSet<FoodItem> getCatalog() {
        return catalog;
    }

    public void addFoodItem(FoodItem item) throws ExceededCapacityException {
        if (catalog.size() >= Storage.MAXIMUM_CAPACITY) {
            throw new ExceededCapacityException("Cannot add more catalog items than: " + Storage.MAXIMUM_CAPACITY);
        }
        catalog.add(item);
    }

    public void removeFoodItem(String itemName) {
        FoodItem item = itemInCatalog(itemName);
        if (item != null) {
            catalog.remove(item);
        } else {
            System.out.println("Item not found in catalog: " + itemName);
        }
    }

    public static FoodItem itemInCatalog(String itemName) {
        FoodItem inCatalog = null;
        for (FoodItem currItem : catalog) {
            if (currItem.sameName(itemName)) {
                inCatalog = currItem;
            }
        }
        return inCatalog;
    }

    public void updateItemPrice(String itemName, double priceNew) throws InvalidValueException {
        if (itemName == null || itemName.trim().isEmpty()) {
            throw new InvalidValueException("Item name cannot be empty.");
        }
        if (priceNew < 0) {
            throw new InvalidValueException("Price must be >= 0.");
        }

        String target = itemName.trim();

        for (FoodItem currItem : catalog) {
            if (currItem.getName().trim().equalsIgnoreCase(target)) {
                currItem.updatePrice(priceNew);
                return;
            }
        }
        throw new InvalidValueException("Item does not exist in the catalog: " + itemName);
    }

    //Revenue
    public void updateRevenue(double amtVal) {
        try {
            if (amtVal <= 0) {
                throw new IllegalArgumentException("Amount cannot be negative or zero, must be greater than 0");

            }
            totalRevenue += amtVal;
            System.out.printf("Succesfully updated the revenue. Current total revenue is: %.2f\n", totalRevenue);
        } catch (IllegalArgumentException e) {
            System.out.println("Revenue Update Fail! " + e.getMessage());
        } catch (Exception e) {
            System.out.println("An unepxected error occured during the update of the revenue" + e.getMessage());
        }
    }

    public void recordOrderHistory(String userName, Order order) {
        Manager manager = getManagerByUsername(userName);
        if (completedOrders.size() >= 20) {
            Queue<Order> recentCompletedOrders = completedOrders.get(manager);
            recentCompletedOrders.poll();
            recentCompletedOrders.offer(order);
            completedOrders.replace(manager, recentCompletedOrders);
        } else {
            Queue<Order> newCompletedOrderList = completedOrders.get(manager);
            newCompletedOrderList.offer(order);
            completedOrders.replace(manager, newCompletedOrderList);
        }
    }

    public double getTotalRevenue() {
        return totalRevenue;
    }

    // Stock
    @Override
    public void displayStorageInfo() {
        System.out.println("Managers: " + managers.size());
        System.out.println("Customers: " + customers.size());
        System.out.println("Orders: " + orders.size());
        System.out.println("Completed Orders: " + completedOrders.size());
        System.out.println(String.format("Total Revenue: $%.2f", totalRevenue));
    }

    public void menuDisplay(Inventory inv) {
        List<StorageUnits.FoodItem> items = new ArrayList<>(catalog);
        System.out.println("\n----- Restaurant menu -----");
        System.out.printf("%-4s %-27s | %-6s | %-5s%n", "#", "Item", "Price", "Stock");
        System.out.println("-----------------------------------------------");
        for (int i = 0; i < items.size(); i++) {
            FoodItem f = items.get(i);
            int stock = inv.getStock(f.getName());
            System.out.printf("%-4d %-27s | $%-5.2f | %-5d%n",
                    (i + 1), f.getName(), f.getPrice(), stock);
        }
        System.out.println();
    }
}
