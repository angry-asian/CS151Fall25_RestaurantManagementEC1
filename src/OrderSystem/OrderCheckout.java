package OrderSystem;

import StorageUnits.Database;
import StorageUnits.FoodItem;
import Users.Customer;
import java.util.HashMap;

public final class OrderCheckout {

    private Customer orderingCust;
    private HashMap<FoodItem, Integer> orderItems;
    private int orderID;
    private double finalOrderCost;
    private static int totalOrderCount = 1;

    private final double SALES_TAX = 0.0925;
    private final double LOYAL_CUST_DISCOUNT = 0.1;
    private final int MIN_LOYAL_CUST_ORDERS = 2;

    /**
     * Construct a new OrderCheckout instance. Initializes internal order storage, assigns a unique order id, and resets final cost.
     */
    public OrderCheckout() {
        orderItems = new HashMap<>();
        totalOrderCount += 1;
        orderID = totalOrderCount;
        finalOrderCost = 0;
    }

    /**
     * Create an Order object from the current cart and associated customer.
     *
     * @param orderingCust the customer placing this order
     * @return a new Order constructed with current cost, customer and a snapshot of the order items
     * @throws IllegalAccessException declared for callers that expect finalization checks
     */
    public Order createOrder(Customer orderingCust) throws IllegalAccessException {
        if (orderingCust == null) {
            throw new IllegalArgumentException("Customer is null.");
        }
        this.orderingCust = orderingCust;
        Order order = new Order(calculateTotal(), orderingCust, new HashMap<>(getOrderItems()));
        return order;
    }

    /**
     * Check whether a given FoodItem is already present in the current cart.
     *
     * @param item the food item to check
     * @return true if the item exists in the cart, false otherwise
     */
    private boolean itemInOrder(FoodItem item) {
        return orderItems.containsKey(item);
    }

    /**
     * Add a quantity of a FoodItem to the current cart. If the item is already present, the quantity is incremented.
     *
     * @param item the food item to add
     * @param quantity the quantity to add (should be >= 1)
     */
    public void addToOrder(FoodItem item, int quantity) {
        if (!itemInOrder(item)) {
            orderItems.put(item, quantity);
        } else {
            orderItems.replace(item, orderItems.get(item) + quantity);
        }
    }

    /**
     * Set the exact quantity for an item already in the cart. If the item is not in the cart an error message is printed and no change is made.
     *
     * @param item the food item to update
     * @param quantity the new quantity to set
     */
    public void setQuantity(FoodItem item, int quantity) {
        if (itemInOrder(item)) {
            orderItems.replace(item, quantity);
        } else {
            System.out.println("Item has not been previously added in the cart");
        }
    }

    /**
     * Remove an item from the current cart. If the item is not present, a message is printed.
     *
     * @param item the food item to remove
     */
    public void removeFromOrder(FoodItem item) {
        if (itemInOrder(item)) {
            orderItems.remove(item);
        } else {
            System.out.println("Item to be removed is not in the cart");
        }
    }

    /**
     * Clear the current cart and reset computed cost fields.
     * Prints confirmation to stdout.
     */
    public void clearOrder() {
        orderItems = new HashMap<>();
        finalOrderCost = 0;
        System.out.println("Cart successfully cleared");
    }

// Viewing Order Methods

    /**
     * Build a printable receipt string for the current cart and ordering customer. Includes item lines, subtotal, discounts, tax, and total.
     *
     * @return receipt string representing the current order
     */
    public String buildReceipt() {
        String receipt = null;

        receipt = "===== Order #" + orderID + " for " + orderingCust.getUserName() + " =====";

        for (FoodItem currItem : orderItems.keySet()) {
            int quantity = orderItems.get(currItem);
            receipt += String.format("\n%s == $%.2f (Quantity: %d)", currItem.getName().trim(), currItem.getPrice(), quantity);
        }

        double subtotal = calculateSubtotal();
        double afterDiscount = subtotal - calculateDiscountAmount(subtotal);
        receipt += String.format("\n\nSubtotal:   \t$%.2f", subtotal);
        receipt += String.format("\nDiscount:\t-$%.2f", calculateDiscountAmount(subtotal));
        receipt += String.format("\nTax:      \t+$%.2f", calculateTax(afterDiscount));
        receipt += String.format("\n\nTotal:    \t+$%.2f%n", calculateTotal());

        return receipt;
    }

    /**
     * Print the current order contents and subtotal to stdout in a readable format. If the cart is empty an error message is printed and no output is produced.
     */
    public void viewOrder() {
        if (orderItems.isEmpty()) {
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
    public String toString() {
        return buildReceipt();
    }

// Cost Calculation Methods

    /**
     * Calculate the subtotal (sum of item price * quantity) for the current cart.
     *
     * @return subtotal as a double
     */
    public double calculateSubtotal() {
        double totalPrice = 0;
        for (FoodItem currItem : orderItems.keySet()) {
            int quantity = orderItems.get(currItem);
            double singlePrice = currItem.getPrice();

            totalPrice += singlePrice * quantity;
        }
        return totalPrice;
    }

    /**
     * Calculate discount amount based on customer loyalty, based on prior orders made.
     *
     * @param subtotal the subtotal amount to apply discount logic to
     * @return the monetary discount (0 if customer is not eligible)
     */
    public double calculateDiscountAmount(double subtotal) {
        int numPastOrders = Database.findCustPrevOrdersByPhone(orderingCust.getPhoneNumber()); // need to resolve dependency
        if (numPastOrders >= MIN_LOYAL_CUST_ORDERS) {
            return subtotal * LOYAL_CUST_DISCOUNT;
        } else {
            return 0;
        }
    }

    /**
     * Calculate tax for the provided taxable amount
     *
     * @param taxableAmount the amount to tax
     * @return tax amount
     */
    public double calculateTax(double taxableAmount) {
        return taxableAmount * SALES_TAX;
    }

    /**
     * Calculate the final total for the current cart (subtotal - discount + tax).
     *
     * @return total payable by the customer
     */
    public double calculateTotal() {
        double orderSubtotal = calculateSubtotal();
        double orderAfterDisc = orderSubtotal - calculateDiscountAmount(orderSubtotal);
        return orderAfterDisc + calculateTax(orderAfterDisc);
    }

// Getters
    public static int getTotalOrderCount() {
        return totalOrderCount;
    }

    public int getOrderID() {
        return orderID;
    }

    public Customer getOrderingCustomer() {
        return orderingCust;
    }

    /**
     * Return the finalized order cost if set.
     *
     * @return final order cost
     * @throws IllegalAccessException if the order has not been finalized yet
     */
    public double getFinalOrderCost() throws IllegalAccessException {
        if (finalOrderCost > 0) {
            return finalOrderCost;
        }
        throw new IllegalAccessException("Order has not been finalized yet, only call after order has been placed");
    }

    public HashMap<FoodItem, Integer> getOrderItems() {
        return orderItems;
    }

}
