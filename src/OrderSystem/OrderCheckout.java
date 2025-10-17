package OrderSystem;

import StorageUnits.Database;
import StorageUnits.FoodItem;
import Users.Customer;
import java.util.HashMap;
import java.util.Map;

public final class OrderCheckout {

    private Customer orderingCustomer;
    private Map<FoodItem, Integer> orderItems;
    private int orderID;
    private double finalOrderCost;
    private static int totalOrderCount = 1;

    private static final double SALES_TAX = 0.0925;
    private static final double LOYALTY_DISCOUNT = 0.1;
    private static final int MIN_ORDER_COUNT_FOR_DISCOUNT = 2;

    public OrderCheckout() {
        orderItems = new HashMap<>();
        this.orderID = ++totalOrderCount;
        this.finalOrderCost = 0;
    }

    public Order createOrder(Customer customer) throws IllegalArgumentException {
        if (customer == null) throw new IllegalArgumentException("Customer cannot be null.");
        this.orderingCustomer = customer;
        return new Order(calculateTotal(), orderingCustomer, new HashMap<>(orderItems));
    }

    private boolean isItemInOrder(FoodItem item) {
        return orderItems.containsKey(item);
    }

    public void addToOrder(FoodItem item, int quantity) {
        if (item == null || quantity <= 0) throw new IllegalArgumentException("Invalid item or quantity.");
        orderItems.merge(item, quantity, Integer::sum);
    }

    public void setQuantity(FoodItem item, int quantity) {
        if (!isItemInOrder(item)) {
            System.out.println("Item not in cart.");
            return;
        }
        if (quantity <= 0) throw new IllegalArgumentException("Quantity must be positive.");
        orderItems.put(item, quantity);
    }

    public void removeFromOrder(FoodItem item) {
        if (isItemInOrder(item)) {
            orderItems.remove(item);
        } else {
            System.out.println("Item not in cart.");
        }
    }

    public void clearOrder() {
        orderItems.clear();
        finalOrderCost = 0;
        System.out.println("Order has been cleared.");
    }

    public String buildReceipt() {
        StringBuilder receipt = new StringBuilder();
        receipt.append("===== Order #").append(orderID).append(" for ").append(orderingCustomer.getUserName()).append(" =====");

        double subtotal = calculateSubtotal();
        double discountAmount = calculateDiscountAmount(subtotal);
        double discountedSubtotal = subtotal - discountAmount;
        double taxAmount = calculateTax(discountedSubtotal);
        double total = discountedSubtotal + taxAmount;

        for (Map.Entry<FoodItem, Integer> entry : orderItems.entrySet()) {
            FoodItem item = entry.getKey();
            int quantity = entry.getValue();
            receipt.append(String.format("\n%s == $%.2f (Quantity: %d)", item.getName().trim(), item.getPrice(), quantity));
        }

        receipt.append(String.format("\n\nSubtotal:   \t$%.2f", subtotal))
               .append(String.format("\nDiscount:\t-$%.2f", discountAmount))
               .append(String.format("\nTax:      \t+$%.2f", taxAmount))
               .append(String.format("\n\nTotal:    \t+$%.2f%n", total));

        return receipt.toString();
    }

    public void viewOrder() {
        if (orderItems.isEmpty()) {
            System.out.println("Your order is empty.");
            return;
        }

        System.out.println("===== Order #" + orderID + " for " + orderingCustomer.getUserName() + " =====");
        for (Map.Entry<FoodItem, Integer> entry : orderItems.entrySet()) {
            FoodItem item = entry.getKey();
            int quantity = entry.getValue();
            System.out.println(item.nameAndCost());
            System.out.println("\tQuantity: " + quantity);
        }

        double subtotal = calculateSubtotal();
        System.out.println("\nSubtotal: $" + subtotal);
    }

    @Override
    public String toString() {
        return buildReceipt();
    }

    private double calculateSubtotal() {
        return orderItems.entrySet().stream()
                .mapToDouble(entry -> entry.getKey().getPrice() * entry.getValue())
                .sum();
    }

    private double calculateDiscountAmount(double subtotal) {
        int pastOrders = Database.findCustPrevOrdersByPhone(orderingCustomer.getPhoneNumber());
        return (pastOrders >= MIN_ORDER_COUNT_FOR_DISCOUNT) ? subtotal * LOYALTY_DISCOUNT : 0;
    }

    private double calculateTax(double subtotal) {
        return subtotal * SALES_TAX;
    }

    public double calculateTotal() {
        double subtotal = calculateSubtotal();
        double discountAmount = calculateDiscountAmount(subtotal);
        double discountedSubtotal = subtotal - discountAmount;
        return discountedSubtotal + calculateTax(discountedSubtotal);
    }

    public static int getTotalOrderCount() {
        return totalOrderCount;
    }

    public int getOrderID() {
        return orderID;
    }

    public Customer getOrderingCustomer() {
        return orderingCustomer;
    }

    public double getFinalOrderCost() throws IllegalStateException {
        if (finalOrderCost <= 0) throw new IllegalStateException("Order not finalized yet.");
        return finalOrderCost;
    }

    public Map<FoodItem, Integer> getOrderItems() {
        return new HashMap<>(orderItems);
    }
}
