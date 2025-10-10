package OrderSystem;

import java.util.HashMap;
import java.util.Scanner;

import StorageUnits.Database;

public final class OrderCheckout implements Comparable<OrderCheckout> {
    public String orderingCustName;
    public HashMap<String, Integer> orderItems;
    public int orderID;
    private static int totalOrderCount = 0;

    private final double SALES_TAX = 0.0925;
    private final double LOYAL_CUST_DISCOUNT = 0.1;
    private final int MIN_LOYAL_CUST_ORDERS = 10;

    public OrderCheckout(String orderingCustName){
        this.orderingCustName = orderingCustName;
        orderItems = new HashMap<>();
        totalOrderCount += 1;
        orderID = totalOrderCount;
    }

    public void createOrder() throws UserExitException{
        Scanner sc = new Scanner(System.in);
        boolean toPayment = false;
        // prompt user choose item from menu, then assign how many they would like, before looping again
        while(!toPayment){
            if(orderItems.isEmpty()){

            }
            else{
                System.out.println("1) Add item to order"); 
                System.out.println("2) Place order");
                System.out.println("3) Change item quantity");
                System.out.println("4) Remove item");
                System.out.println("5) Clear cart");
                System.out.println("EXIT");
                System.out.print("Choose an option: ");

                String input = sc.nextLine();
                input = input.toLowerCase();
                switch (input) {
                    case "1": // TEMPORARY
                        System.out.println("Item Added"); 
                        break;
                    case "2": // TEMPORARY
                        System.out.println("Order placed successfully! Thank you for your purchase. Here is your reciept"); 
                        System.out.println(buildReceipt());
                        break;
                    case "3": // TEMPORARY
                        System.out.println("Item quantity changed"); 
                        break;
                    case "4": // TEMPORARY
                        System.out.println("Item removed"); 
                        break;
                    case "5": // TEMPORARY
                        System.out.println("Cart cleared"); 
                        break;
                    case "exit": 
                        throw new UserExitException(); //TO IMPLEMENT
                        break;
                    default: 
                        System.out.println("Unknown option: '" + input + "'. Please enter a valid option");
                }
            }
            }
        }
    }

    private boolean itemInOrder(String foodItem){
        return orderItems.containsKey(foodItem);
    }

    public void addToOrder(String foodItem, int quantity){
        if(!orderItems.containsKey(foodItem)){
            orderItems.put(foodItem, quantity);
        }
        else{
            orderItems.replace(foodItem, orderItems.get(foodItem)+quantity);
        }
    }

    public void setQuantity(String foodItem, int quantity){
        orderItems.replace(foodItem, quantity);
    }

    public void removeFromOrder(String foodItem){
        if(!orderItems.containsKey(foodItem)){
            orderItems.remove(foodItem);
        }
        else{
            System.out.println("Item to be removed is not in the cart");
        }
    }

    public void clearOrder(){
        orderItems = new HashMap<>();
    }

    public String buildReceipt(){
        // TO IMPLEMENT
    }

    public void viewOrder(){
        // TO IMPLEMENT
    }

    public String toString(){
        // TO IMPLEMENT
    }

    public double calculateSubtotal(){
        // Dependent on Inventory
    }

    public double calculateDiscountAmount(double subtotal){
        int numPastOrders = Database.getPastUserOrders(orderingCustName); // need to resolve dependency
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
        double orderAfterDisc = orderSubtotal - calculateDiscountAmount(orderAfterDisc);
        return orderAfterDisc + calculateTax(orderAfterDisc);
    }

    public int compareTo(OrderCheckout otherOrder){
        return orderID - otherOrder.getOrderID();
    }

    public static int getTotalOrderCount(){
        return totalOrderCount;
    }

    public int getOrderID(){
        return orderID;
    }

    public String getOrderingCustName() {
        return orderingCustName;
    }

    // Thank you for shopping with us
    // confirmation of order -> printing reciept 
    // After tax gets printed to user, but before tax is stored for revenue
    // Add discount
    // order id

}

