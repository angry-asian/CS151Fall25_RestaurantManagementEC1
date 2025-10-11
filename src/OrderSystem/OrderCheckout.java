package OrderSystem;

import java.util.HashMap;
import StorageUnits.Database;
import StorageUnits.FoodItem;
import Users.Customer;

public final class OrderCheckout {
    private Customer orderingCust;
    private HashMap<FoodItem, Integer> orderItems;
    private int orderID;
    private double finalOrderCost;
    private static int totalOrderCount = 0;

    private final double SALES_TAX = 0.0925;
    private final double LOYAL_CUST_DISCOUNT = 0.1;
    private final int MIN_LOYAL_CUST_ORDERS = 10;

    public OrderCheckout(){
        orderItems = new HashMap<>();
        totalOrderCount += 1;
        orderID = totalOrderCount;
        finalOrderCost = 0;
    }

    public Order createOrder(Customer orderingCust) throws IllegalAccessException {
        if (orderingCust == null) {
            throw new IllegalArgumentException("Customer is null.");
        }
        this.orderingCust = orderingCust;
        Order order = new Order(calculateTotal(), orderingCust, new HashMap<>(getOrderItems()));
        getOrderItems().clear();
        this.finalOrderCost = 0;
        return order;
    }


    private boolean itemInOrder(FoodItem item){
        return orderItems.containsKey(item);
    }

    public void addToOrder(FoodItem item, int quantity){
        if(!itemInOrder(item)){
            orderItems.put(item, quantity);
        }
        else{
            orderItems.replace(item, orderItems.get(item)+quantity);
        }
    }

    public void setQuantity(FoodItem item, int quantity){
        if(itemInOrder(item)){
            orderItems.replace(item, quantity);
        }
        else{
            System.out.println("Item has not been previously added in the cart");
        }
    }

    public void removeFromOrder(FoodItem item){
        if(itemInOrder(item)){
            orderItems.remove(item);
        }
        else{
            System.out.println("Item to be removed is not in the cart");
        }
    }

    public void clearOrder(){
        orderItems = new HashMap<>();
        finalOrderCost = 0;
        System.out.println("Cart successfully cleared");
    }

// Viewing Order Methods

    public String buildReceipt(){
        String receipt = null;

        receipt = "===== Order #" + orderID + " for " + orderingCust.getUserName() + " =====";
    
        for (FoodItem currItem : orderItems.keySet()) {
            int quantity = orderItems.get(currItem);
            String itemAndCost = currItem.nameAndCost();
    
            receipt += "\n" + itemAndCost + "\n";
            receipt += "\tQuantity: " + quantity;
        }

        double subtotal = calculateSubtotal();
        double afterDiscount = subtotal - calculateDiscountAmount(subtotal);
        receipt += "\n\nSubtotal:\t$" + subtotal;
        receipt += "\nDiscount:\t-$" + calculateDiscountAmount(subtotal);
        receipt += "\nTax:\t+$" + calculateTax(afterDiscount);
        receipt += "\n\nTotal:\t+$" + calculateTotal() + "\n";

        return receipt;
    }

    public void viewOrder(){
        if(orderItems.isEmpty()) {
            System.out.println("Your order is empty.");
            return;
        }
    
        System.out.println("===== Order #" + orderID + " for " + orderingCust.getUserName() + " =====");
    
        for (FoodItem currItem : orderItems.keySet()) {
            int quantity = orderItems.get(currItem);
    
            String itemAndCost = currItem.nameAndCost();
    
            System.out.println(itemAndCost);
            System.out.println("\tQuantity: " + quantity);
        }

        System.out.println("\nSubtotal: " + calculateSubtotal());
    }

    @Override
    public String toString(){
        return buildReceipt();
    }

// Cost Calculation Methods

    public double calculateSubtotal(){
        double totalPrice = 0;
        for (FoodItem currItem : orderItems.keySet()) {
            int quantity = orderItems.get(currItem);
            double singlePrice = currItem.getPrice();

            totalPrice += singlePrice*quantity;
        }
        return totalPrice;
    }

    public double calculateDiscountAmount(double subtotal){
        int numPastOrders = Database.findCustPrevOrdersByPhone(orderingCust.getPhoneNumber()); // need to resolve dependency
        if(numPastOrders >= MIN_LOYAL_CUST_ORDERS){
            return subtotal*LOYAL_CUST_DISCOUNT;
        }
        else{
            return 0;
        }
    }

    public double calculateTax(double taxableAmount){
        return taxableAmount * SALES_TAX;
    }

    public double calculateTotal(){
        double orderSubtotal = calculateSubtotal();
        double orderAfterDisc = orderSubtotal - calculateDiscountAmount(orderSubtotal);
        return orderAfterDisc + calculateTax(orderAfterDisc);
    }

// Getters

    public static int getTotalOrderCount(){
        return totalOrderCount;
    }

    public int getOrderID(){
        return orderID;
    }

    public Customer getOrderingCustomer() {
        return orderingCust;
    }

    public double getFinalOrderCost() throws IllegalAccessException {
        if(finalOrderCost > 0){
            return finalOrderCost;
        }
        throw new IllegalAccessException("Order has not been finalized yet, only call after order has been placed");
    }

    public HashMap<FoodItem, Integer> getOrderItems() {
        return orderItems;
    }

}

