package StorageUnits;

import Exceptions.ExceededCapacityException;
import OrderSystem.Order;
import Users.Customer;
import Users.Manager;
import java.util.HashMap;
import java.util.Map;

public class Database implements Storage {
    private static Map<String, Manager> managers = new HashMap<>();
    private static Map<String, Customer> customers = new HashMap<>();
    private static Map<String, Order> orders = new HashMap<>();
    private static Map<String, Double> catalog = new HashMap<>();
    private double totalRevenue = 0.0;

    public Database()
    {
        initializeCatalog();
        initializeUsers();
    }

    private void initializeUsers()
    {
        managers.put("johnd", new Manager("johnd",12345));
        customers.put("999-999-9999", new Customer("Example User", "999-999-9999", 3 ));
    }
    private void initializeCatalog(){
        catalog.put("Pizza", 12.99);
        catalog.put("PBJ", 5.99);
        catalog.put("Steak", 18.50);
        catalog.put("Salad", 7.25);
    }

    // Manager & Customer

    public void addManager(String idVal, Manager manager)
    {
        managers.put(idVal, manager);
    }


    public boolean removeCustomerByPhone(String phone) 
    {
    return customers.remove(phone) != null;
    }


    public void addCustomer(Customer cust) throws ExceededCapacityException{
        if(customers.size() > Storage.MAXIMUM_CAPACITY)
        {
            throw new ExceededCapacityException("Cannot add more customers than the following amount: " + Storage.MAXIMUM_CAPACITY);
        }
        else{
            customers.put(cust.getPhoneNumber(), cust);
            System.out.println("Added customer: " + cust.getUserName());
        }
    }

    public Customer getCustByPhone(String phone)
    {
        return customers.get(phone);
    }

    public Manager getManagerByUsername(String username) 
    {
        return managers.get(username);
    }

    public boolean verifyManagerCredentials(String username, int pin) 
    {
        Manager m = managers.get(username);
        return m != null && m.verifyPIN(pin);
    }

    public void clearManager()
    {
        managers.clear();
        System.out.println("All the customers are cleared from the database.");
    }

    public void clearCustomer(){
        customers.clear();
        System.out.println("All the admins are cleared from the database.");
    }

    // Order

    public void addOrder(String orderID, Order order)
    {
        orders.put(orderID,order);
    }
    
    public Map<String, Order> getAllOrders()
    {
        return orders;
    }

    public Order getMostRecentOrder()
    {
        if(orders.isEmpty())
        {
            return null;
        }
        Order recent = null;
        for(Order oVal: orders.values())
        {
            recent = oVal;

        }
        return recent;
    }

    public void removeOrder(int orderID)
    {
        orders.remove(orderID);
    }

    // Catalog

    public Map<String, Double> getCatalog()
    {
        return catalog;
    }

    public void updateItemPrice(String itemName, double priceNew) throws Exception
    {
        if(!catalog.containsKey(itemName))
        {
            throw new IllegalArgumentException("Item does not exist in the catalog: " + itemName);
        }
        else{
            catalog.put(itemName,priceNew);
            System.out.println("Updated the " + itemName + " price to $" + priceNew);
        }
    }

    //Revenue

    public void updateRevenue(double amtVal){
        try{
            if(amtVal <=0)
            {
                throw new IllegalArgumentException("Amount cannot be negative or zero, must be greater than 0");

            }
            totalRevenue += amtVal;
            System.out.printf("Succesfully updated the revenue. Current total revenue is: %.2f", totalRevenue);
        }

        catch(IllegalArgumentException e)
        {
            System.out.println("Revenue Update Fail! " + e.getMessage());
        }
        catch(Exception e)
        {
            System.out.println("An unepxected error occured during the update of the revenue" + e.getMessage());
        }
    }

     public double getTotalRevenue()
    {
        return totalRevenue;
    }

    
    // Stock
    public void increaseStock(String itemName, int amount)
    {
        System.out.println("Increased stock of " + itemName + " by " + amount + "units.");
    }

    @Override
    public void displayStorageInfo() {
        System.out.println("Managers: " + managers.size());
        System.out.println("Customers: " + customers.size());
        System.out.println("Orders: " + orders.size());
        System.out.println("Total Revenue: " + totalRevenue);
    }

}
