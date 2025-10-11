package Users;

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
    public boolean deleteUser(Database db) {
        boolean removed = db.removeCustomerByPhone(getPhoneNumber());
        if (removed) {
            System.out.println("Succesfully Delete");
        } else {
            System.out.println("Unsuccessful Delete");
        }
        return removed;
    }

    public void updatePhoneNumber(String newPhone) {
        if (newPhone == null || newPhone.trim().isEmpty()) {
            throw new IllegalArgumentException("Phone number cannot be empty.");
        }
        this.phone = newPhone;
    }
    @Override
    public void processOrder(Inventory inv, Database db, OrderCheckout oc){
        oc = new OrderCheckout();
        oc.createOrder(this);
        
        try{
            db.addOrder(new Order(oc.getOrderID(), oc.getFinalOrderCost(), this, oc.getOrderItems()));
            incrementOrder();
            System.out.println(inv.toString() + db.toString());
        }
        catch(IllegalAccessException e) {
            System.out.println("Order placement failed. Please start a new order.");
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
