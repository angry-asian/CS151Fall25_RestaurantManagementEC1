package OrderSystem;

import java.util.HashMap;
import java.util.Scanner;
import StorageUnits.Database;
import StorageUnits.FoodItem;
import Users.Customer;
import app.UI;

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

    public void createOrder(Customer orderingCust) {
        Scanner sc = new Scanner(System.in);
        boolean toPayment = false;
        this.orderingCust = orderingCust;

        // prompt user choose item from menu, then assign how many they would like, before looping again
        while(!toPayment){
            if(orderItems.isEmpty()){
                FoodItem item = promptValidFoodItem("Provide the name of the item you would like to add to order:", sc);
                int quantity = UI.promptNumber("How many " + item.getName() + "would you like? (Enter as a number)", sc);
                addToOrder(item, quantity);
            }
            else{
                System.out.println("How would you like to proceed? (Enter an option number)");
                System.out.println("1) Place order"); 
                System.out.println("2) Add item to order");
                System.out.println("3) Change item quantity");
                System.out.println("4) Remove item");
                System.out.println("5) Cancel order");
                System.out.println("EXIT");

                String input = sc.nextLine();
                input = input.toLowerCase();
                switch (input) {
                    case "1": // TEMPORARY
                        if(orderItems.isEmpty()){
                            System.out.println("Order cannot be empty. Please add an item before placing an order.");
                        }
                        else{
                            System.out.println("Order placed successfully! Thank you for your purchase. Here is your receipt"); 
                            System.out.println(buildReceipt());
                            toPayment = true;
                        }
                        break;
                    case "2":
                        FoodItem item = promptValidFoodItem("Provide the name of the item you would like to add to order:", sc);
                        int quantity = UI.promptNumber("How many " + item.getName() + "would you like? (Enter as a number)", sc);
                        addToOrder(item, quantity);
                        break;
                    case "3":
                        item = promptValidFoodItem("Provide the name of the item you would like to change quantity of:", sc);
                        quantity = UI.promptNumber("How many " + item.getName() + "would you like? (Enter as a number)", sc);
                        setQuantity(item, quantity);
                        break;
                    case "4":
                        item = promptValidFoodItem("Provide the name of the item you would like to remove from the order:", sc);
                        removeFromOrder(item);
                        break;
                    case "5":
                        clearOrder();
                        toPayment = true;
                        break;
                    case "exit": 
                        //throw new UserExitException(); //TO IMPLEMENT
                        break;
                    default: 
                        System.out.println("Unknown option: '" + input + "'. Please enter a valid option");
                }
            }
        }
    }

    private FoodItem promptValidFoodItem(String message, Scanner sc) {
        boolean invalidItem = true;
        FoodItem item = null;
        while(invalidItem){
            System.out.println(message);
            String input = sc.nextLine();
            item = Database.itemInCatalog(input);
            if(item != null){
                invalidItem = false;
            }
            else{
                System.out.println("Food Item entered is not on the menu. Please input again.");
            }
        }
        return item;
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

