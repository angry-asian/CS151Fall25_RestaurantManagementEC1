package OrderSystem;

import StorageUnits.FoodItem;
import Users.Customer;
import java.util.HashMap;

public class Order implements Comparable<Order> {

    private double finalPrice;
    private Customer customer;
    private HashMap<FoodItem, Integer> finalOrder = new HashMap<>();
    private int orderID;
    private static int nextOrderID = 1;

    /**
     * Construct a new Order instance.
     *
     * @param finalPrice the total price charged for this order
     * @param customer the Customer who placed this order
     * @param finalOrder a map of FoodItem to quantity for the items in the order
     */
    public Order(double finalPrice, Customer customer, HashMap<FoodItem, Integer> finalOrder) {
        this.orderID = nextOrderID;
        this.finalPrice = finalPrice;
        this.customer = customer;
        this.finalOrder = finalOrder;
        nextOrderID++;
    }

    public int getOrderID() {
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
    public String toString() {
        return String.format("Order #%d by %s%nOrder contents: %s%nCost: $%.2f", orderID, customer.getUserName(), finalOrder, finalPrice);
    }

    /**
     * Compare orders by their order ID to provide ordering.
     */
    @Override
    public int compareTo(Order otherOrder) {
        return orderID - otherOrder.getOrderID();
    }
}
