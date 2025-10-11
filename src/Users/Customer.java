package Users;

import Exceptions.ExceededCapacityException;
import Exceptions.MissingUserException;
import OrderSystem.Order;
import OrderSystem.OrderCheckout;
import StorageUnits.Database;
import StorageUnits.Inventory;

public class Customer extends User {

    private String phone;
    private int orderCount;


    public Customer(String name, String phoneNum) 
    {
        super(name);
        this.phone = phoneNum;
        this.orderCount = 0;

    }

    public Customer(String name, String phoneNum, int orderCount) 
    {
        super(name);
        this.phone = phoneNum;
        this.orderCount = orderCount;

    }


    public String getPhoneNumber()
    {
        return phone;
    }


    public boolean isReturningCustomer() 
    {
        return orderCount > 0;
    }

    public int getOrderCount(){
        return orderCount;
    }

    public void incrementOrder()
    {
        orderCount++;
    }


    @Override
    public void deleteUser(Database db) {
        try{
            System.out.println("Customer: " + userName + " has been deleted");
            db.removeCustomerByPhone(phone);
        }
        catch(Exceptions.MissingUserException e){
            System.out.println("Delete failed: " + e.getMessage());
        }
        catch (Exception e) {
            System.out.println("Delete failed: unexpected error.");
        }
    }

    public void updatePhoneNumber(String newPhone) {
        if (newPhone == null || newPhone.trim().isEmpty()) {
            throw new IllegalArgumentException("Phone number cannot be empty.");
        }
        this.phone = newPhone;
    }
    @Override
    public void processOrder(Inventory inv, Database db, OrderCheckout oc){
        try{
            Order order = oc.createOrder(this);
            db.addOrder(order);
            incrementOrder();
            System.out.println(inv.toString() + db.toString());
        }
        catch(IllegalAccessException e) {
            System.out.println("Order placement failed. Please start a new order.");
            cancelOrder(inv, db, oc);
        }
        catch(ExceededCapacityException e) {
            System.out.println("Order placement failed: system at capacity.");
            cancelOrder(inv, db, oc);
        }
    } 

    public void cancelOrder(Inventory inv, Database db, OrderCheckout oc){
        System.out.println("Order #" + oc.getOrderID() + " cancelled.");
    }
    
    @Override
    public String welcomeMessage() 
    {
        if(orderCount > 0)
        {
            return("Welcome Back " + this.userName + "!" + " You have placed " + orderCount + " orders with us.");
        }
        else
        {
            return("Welcome " + this.userName + "!");
        }
    }

    @Override
    public String toString()
    {
        return "Customer[Name='" + getUserName() + "', Phone='" + phone + "', order count=" + orderCount + "]";
    }
    
}
