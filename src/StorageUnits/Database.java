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

    public Map<String, Double> getCatalog() {
    return catalog;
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

    public void addManager(String idVal, Manager manager)
    {
        managers.put(idVal, manager);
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

    public void clearCustomers()
    {
        customers.clear();
        System.out.println("All the customers are cleared from the database.");
    }

    public void clearAdmins(){
        managers.clear();
        System.out.println("All the admins are cleared from the database.");
    }

    public void updateItemPrice(String itemName, double priceNew)
    {
        if(!catalog.containsKey(itemName))
        {
            throw new IllegalArgumentException("Item does not exist in the catalog: " + itemName);
        }
        else{
            catalog.put(itemName,priceNew);
        }
    }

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

    @Override
    public void displayStorageInfo() {
        System.out.println("Managers: " + managers.size());
        System.out.println("Customers: " + customers.size());
        System.out.println("Orders: " + orders.size());
        System.out.println("Total Revenue: " + totalRevenue);
    }

    public double getTotalRev()
    {
        return totalRevenue;
    }

}
