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


    public Order(int orderID, double finalPrice, Customer customer, HashMap<FoodItem, Integer> finalOrder){
        this.orderID = orderID;
        this.finalPrice = finalPrice;
        this.customer = customer;
        this.finalOrder = finalOrder;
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
