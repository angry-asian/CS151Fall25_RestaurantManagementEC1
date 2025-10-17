package Users;

import Exceptions.ExceededCapacityException;
import OrderSystem.Order;
import OrderSystem.OrderCheckout;
import StorageUnits.Database;
import StorageUnits.FoodItem;
import StorageUnits.Inventory;

/**
 * The Customer class represents users of the ordering system who place food orders.
 * Each customer has a name, phone number, and a count of how many orders they've placed.
 */
public class Customer extends User {

    private String phone;
    private int orderCount;

    /**
     * Constructor for new customers.
     * @param name customer name
     * @param phoneNum phone number
     */
    public Customer(String name, String phoneNum) {
        super(name);
        this.phone = phoneNum;
        this.orderCount = 0;
    }

    /**
     * Constructor for existing customers with prior orders.
     * @param name customer name
     * @param phoneNum phone number
     * @param orderCount number of orders already placed
     */
    public Customer(String name, String phoneNum, int orderCount) {
        super(name);
        this.phone = phoneNum;
        this.orderCount = orderCount;
    }

    /**
     * Retrieves customer's phone number.
     */
    public String getPhoneNumber() {
        return phone;
    }

    /**
     * Checks if the customer is a returning user.
     */
    public boolean isReturningCustomer() {
        return orderCount > 0;
    }

    /**
     * Gets total orders placed by the customer.
     */
    public int getOrderCount() {
        return orderCount;
    }

    /**
     * Increments the customer's order count by 1.
     */
    public void incrementOrder() {
        orderCount++;
    }

    /**
     * Deletes this customer from the database.
     * @param db database instance
     */
    @Override
    public void deleteUser(Database db) {
        try {
            System.out.println("Customer: " + userName + " has been deleted");
            db.removeCustomerByPhone(phone);
        } catch (Exceptions.MissingUserException e) {
            System.out.println("Delete failed: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Delete failed: unexpected error.");
        }
    }

    /**
     * Updates the customer's phone number.
     * @param newPhone new phone number
     */
    public void updatePhoneNumber(String newPhone) {
        if (newPhone == null || newPhone.trim().isEmpty()) {
            throw new IllegalArgumentException("Phone number cannot be empty.");
        }
        this.phone = newPhone.trim();
    }

    /**
     * Allows a customer to place an order.
     * @param inv inventory instance
     * @param db database instance
     * @param oc order checkout instance
     */
    @Override
    public void processOrder(Inventory inv, Database db, OrderCheckout oc) {
        if (oc == null) {
            System.out.println("Order failed: checkout system unavailable.");
            return;
        }

        try {
            Order order = oc.createOrder(this);
            db.addOrder(order);
            incrementOrder();
            System.out.println("Order placed successfully. Thank you, " + getUserName() + "!");
        } catch (ExceededCapacityException e) {
            System.out.println("Order placement failed: system at capacity.");
            cancelAllOrder(oc);
        }
    }

    /**
     * Cancels all items in the current checkout.
     * @param oc order checkout instance
     */
    public void cancelAllOrder(OrderCheckout oc) {
        if (oc != null) {
            oc.clearOrder();
            System.out.println("All items in your order have been cancelled.");
        }
    }

    /**
     * Cancels a specific item from the current checkout.
     * @param oc order checkout instance
     * @param toRemove the food item to remove
     */
    public void cancelOrder(OrderCheckout oc, FoodItem toRemove) {
        if (oc != null && toRemove != null) {
            oc.removeFromOrder(toRemove);
            System.out.println("Item '" + toRemove.getName() + "' removed from your order.");
        }
    }

    /**
     * Generates a personalized welcome message.
     */
    @Override
    public String welcomeMessage() {
        if (orderCount > 0) {
            return "Welcome Back " + this.userName + "! You have placed " + orderCount + " orders with us.";
        } else {
            return "Welcome " + this.userName + "!";
        }
    }

    /**
     * Returns string representation of the customer.
     */
    @Override
    public String toString() {
        return "Customer[Name='" + getUserName() + "', Phone='" + phone + "', order count=" + orderCount + "]";
    }
}
