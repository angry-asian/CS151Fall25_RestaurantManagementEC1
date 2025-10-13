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

/**
 * The main purpose of the Database is to basically store all important system data for our Food ordering application.
 * Its purpose is to basically handle the managers, customer, any of the orders, catalog items and the total revenue.
 */
public class Database implements Storage {

    private static Map<String, Manager> managers = new HashMap<>();
    private static Map<String, Customer> customers = new HashMap<>();
    private static Map<Integer, Order> orders = new HashMap<>();
    private static TreeSet<FoodItem> catalog = new TreeSet<FoodItem>();
    private static Map<Manager, Queue<Order>> completedOrders = new HashMap<>();
    private double totalRevenue = 0.0;

    // The constructor initializes the database with the default users and items on the catalog
    public Database()
    {
        initializeCatalog();
        initializeUsers();
    }

    /**
     * The main purpose of the method is to add default managers and customers to the system. 
     */
    private void initializeUsers()
    {
        managers.put("johnd", new Manager("johnd",12345));
        completedOrders.put(managers.get("johnd"), new LinkedList<>());
        customers.put("999-999-9999", new Customer("Example User", "999-999-9999", 3 ));
        customers.put("888-888-8888", new Customer("Another User", "888-888-8888", 5 ));
        customers.put("777-777-7777", new Customer("Third User", "777-777-7777", 2 ));
    }

    // This method adds the food items to the catalog which is displayed to the users when they try to access the menu.
    private void initializeCatalog(){
        catalog.add(new FoodItem("Pepperoni Pizza ", "Hand-tossed crust, mozzarella, pepperoni", 11.49));
        catalog.add(new FoodItem("House Salad with Mandarins", "Mixed greens, mandarin oranges, cucumbers, red onion, candied pecans, citrus vinaigrette", 8.49));
        catalog.add(new FoodItem("Cacio e Pepe ", "Spaghetti tossed with pecorino romano and cracked black pepper", 13.49));
        catalog.add(new FoodItem("Chocolate Lava Cake ", "Warm molten-center cake, cocoa dust, vanilla drizzle", 6.25));
        catalog.add(new FoodItem("Chicken Parmesan ", "Crispy breaded chicken, marinara, melted mozzarella, served with spaghetti", 15.49));
    }

    // Manager & Customer
    /**
     * This method adds a manager to the database, so when a manager profile is created it gets registered into the system.
     * @throws ExceededCapacityException The method also throws ExceededCapacityException which is a specific Exception type we defined so that when
     * maximum storage is exceeded the Exception gets thrown and caught properly with a meaninful message displayed.
     * @param idVal which is the unique ID each manager for differentiating it from customers
     * @param manag which is the manager object 
     */
    public void addManager(String idVal, Manager manag) throws ExceededCapacityException
    {
        if(managers.size() + 1 > Storage.MAXIMUM_CAPACITY)
        {
            throw new ExceededCapacityException("Cannot add more managers than the following amount: " + Storage.MAXIMUM_CAPACITY);
        } else {
            managers.put(idVal, manag);
            System.out.println("Added manager: " + manag.getUserName());
            completedOrders.put(manag, new LinkedList<>());
        }
    }

    /**
     * This method adds customer to database.
     * @param cust which is a Customer object
     * @throws ExceededCapacityException method throws ExceededCapacityException incase maximum capacity is exceeded
     */
    public void addCustomer(Customer cust) throws ExceededCapacityException
    {
        if(customers.size() + 1 > Storage.MAXIMUM_CAPACITY)
        {
            throw new ExceededCapacityException("Cannot add more customers than the following amount: " + Storage.MAXIMUM_CAPACITY);
        } else {
            customers.put(cust.getPhoneNumber(), cust);
            System.out.println("Added customer: " + cust.getUserName());
        }
    }

    /**
     * The method removes a customer by making use of its phone number to trace the customer
     * @param phone which is the customers phone number 
     * @return a boolean value (true or false) if the customer is successfully removed
     * @throws MissingUserException in a situation where no user exists with that particular phone number
     */
    public boolean removeCustomerByPhone(String phone) throws MissingUserException
    {
        if (getCustByPhone(phone) == null) {
            throw new MissingUserException("No customer with phone: " + phone);
        }
        return customers.remove(phone) != null;
    }

    /**
     * This method removes a manager by utilising the username 
     * @param username managers username
     * @return the boolean value true if manager is removed successfully
     * @throws MissingUserException incase such a manager does not exist
     */
    public boolean removeManagerByUsername(String username) throws MissingUserException
    {
        if (getManagerByUsername(username) == null) {
            throw new MissingUserException("No manager with username: " + username);
        }
        Manager m = managers.get(username);
        completedOrders.remove(m);
        return managers.remove(username) != null;
    }

    /**
     * This method returns a map of all the customers currently in the system
     * @return the customers in the system
     */
    public Map<String, Customer> getAllCustomers()
    {
        return customers;
    }

    /**
     * The purpose of this method is to return a specific customer by their phone number.
     * @param phone the customers phone number, which gets used to return the specific customer
     * @return the customer 
     */
    public Customer getCustByPhone(String phone)
    {
        return customers.get(phone);
    }

    /**
     * This method retrieves how many orders have been made by a customer previously
     * @param phone traces customer using the phone number
     * @return the customer
     */
    public static int findCustPrevOrdersByPhone(String phone){
        return customers.get(phone).getOrderCount();
    }

    /**
     * This method returns a manager by their username 
     * @param username the managers username
     * @return the manager using the username to trace the specific manager
     */
    public Manager getManagerByUsername(String username) 
    {
        return managers.get(username);
    }

    /**
     * Verifies the managers login credentials 
     * @param username manager username
     * @param pin the unique ID for each manager 
     * @return boolean value to verfiy login validity
     */
    public boolean verifyManagerCredentials(String username, int pin) 
    {
        Manager m = managers.get(username);
        return m != null && m.verifyPIN(pin);
    }

    /**
     * Removes the customers from the database.
     */
    public void clearCustomer(){
        customers.clear();
        System.out.println("\nAll the customer are cleared from the database.");
    }

    // Order
    
    /**
     * Adds an order to database
     * @param order the order which needs to be added to database
     * @throws ExceededCapacityException incase order capacity is exceeded
     */
    public void addOrder(Order order) throws ExceededCapacityException
    {
        if(orders.size() + 1 > Storage.MAXIMUM_CAPACITY)
        {
            throw new ExceededCapacityException("Cannot add more customers than the following amount: " + Storage.MAXIMUM_CAPACITY);
        } else {
            orders.put(order.getOrderID(), order);
        }

    }

    /**
     * Retriews the current orders in database
     * @return all the orders
     */
    public Map<Integer, Order> getAllOrders()
    {
        return orders;
    }

    /**
     * Gets the most recent order made
     * @return latest order made 
     */
    public Order getMostRecentOrder()
    {
        if(orders.isEmpty())
        {
            return null;
        }
        for (Order oVal : orders.values()) {
            return oVal;

        }
        return null;
    }

    /**
     * Purpose of this method is to remove orders from database
     * @param orderId the unqiue ID for each order
     * @return boolean value if order was removed successfully
     */
    public boolean removeOrder(int orderId) {
        Order o = orders.remove(orderId);
        return (o != null);
    }

    // Catalog
    
    /**
     * The method returns the catalog of food items that are avaiilable.
     * @return a Treeset of food items objects
     */
    public TreeSet<FoodItem> getCatalog()
    {
        return catalog;
    }

    /**
     * Adds food item to catalog
     * @param item the food item that needs to be added
     * @throws ExceededCapacityException incase catalog capacity gets exceeded
     */
    public void addFoodItem(FoodItem item) throws ExceededCapacityException {
        if (catalog.size() >= Storage.MAXIMUM_CAPACITY) {
            throw new ExceededCapacityException("Cannot add more catalog items than: " + Storage.MAXIMUM_CAPACITY);
        }
        catalog.add(item);
    }

    /**
     * The method removes the specific food item
     * @param itemName the food item that needs to be remove
     */
    public void removeFoodItem(String itemName) {
        FoodItem item = itemInCatalog(itemName);
        if (item != null) {
            catalog.remove(item);
        } else {
            System.out.println("Item not found in catalog: " + itemName);
        }
    }

    /**
     * This methodd checks is a particular food item exists in the catalog
     * 
     * @param itemName the name of food item
     * @return the food item if its found else the output is null
     */
    public static FoodItem itemInCatalog(String itemName){
        FoodItem inCatalog = null;
        for (FoodItem currItem : catalog) {
            if (currItem.sameName(itemName)) {
                inCatalog = currItem;
            }
        }
        return inCatalog;
    }

    /**
     * Main purpose of this method is to update the prices of the food items listed in the catalog
     * @param itemName the food item whos value needs to be updated 
     * @param priceNew the new price that needs to be allocated to the food item
     * @throws InvalidValueException incase invalid value input occurs or name is empty
     */
    public void updateItemPrice(String itemName, double priceNew) throws InvalidValueException
    {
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

    /**
     * This method updates revenue 
     * @param amtVal the value that needs to be added to current revenue to keep revenue value updated
     */
    public void updateRevenue(double amtVal){
        try{
            if(amtVal <=0)
            {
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

    /**
     * Records a completed order for customers
     * @param userName the name of customer
     * @param order the Order that is completed 
     */
    public void recordOrderHistory(String userName, Order order){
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
    
    /**
     * The method outputs the total revenue of the food ordering system.
     * @return the total revenue
     */
    public double getTotalRevenue()
    {
        return totalRevenue;
    }
    
    // Stock

    /**
     * This method basically outputs the all the statistical information of the stored data in the database.
     * Such as the number of customer, managers, orders that were completed and the total revenue.
     */
    @Override
    public void displayStorageInfo() {
        System.out.println("Managers: " + managers.size());
        System.out.println("Customers: " + customers.size());
        System.out.println("Orders: " + orders.size());
        System.out.println("Completed Orders: " + completedOrders.size());
        System.out.println(String.format("Total Revenue: $%.2f", totalRevenue));
    }
    
    /**
     * The method displays the food menu which has the item names, prices of food items, and quantity.
     * @param inv the instance of Inventory that is used to get stock information
     */
    public void menuDisplay(Inventory inv){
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
