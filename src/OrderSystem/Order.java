package OrderSystem;

import java.util.HashMap;
import StorageUnits.FoodItem;
import Users.Customer;


public class Order implements Comparable<Order> 
{
    private double finalPrice;
    private Customer customer;
    private HashMap<FoodItem, Integer> finalOrder = new HashMap<>();
    private int orderID;
    private static int nextOrderID = 0;


    public Order(double finalPrice, Customer customer, HashMap<FoodItem, Integer> finalOrder){
        this.orderID = nextOrderID;
        this.finalPrice = finalPrice;
        this.customer = customer;
        this.finalOrder = finalOrder;
        nextOrderID++;
    }

    public int getOrderID()
    {
        return orderID;
    }

    public double getFinalPrice() {
        return finalPrice;
    }

    public HashMap<FoodItem, Integer> getFinalOrder() {
        return finalOrder;
    }

    public Customer getCustomer() {
        return customer;
    }

    @Override
    public String toString()
    {
        return "Order #" + orderID + " by " + customer.getUserName() + "\nOrder contents: " + finalOrder.toString() + "\nCost: $" + finalPrice;
    }

    @Override
    public int compareTo(Order otherOrder){
        return orderID - otherOrder.getOrderID();
    }
}
