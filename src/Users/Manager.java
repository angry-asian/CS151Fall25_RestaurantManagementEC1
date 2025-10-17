package Users;

import OrderSystem.Order;
import OrderSystem.OrderCheckout;
import StorageUnits.Database;
import StorageUnits.FoodItem;
import StorageUnits.Inventory;
import java.util.Map;

/**
 * The Manager class is responsible for overseeing the food ordering system operations such as processing orders,
 * making changes to the food item prices, and managing the quantity, stock of the food items. Also since there are two
 * types of users Customer and Managers thus the managers have a unique employee ID which differentiates them
 * from Customers and this unique ID is used for login purposes.
 */
public class Manager extends User {

    private int adminPIN;
    private int ordersFulfilledCount;

    /**
     * The Constructor makes a new manager with a provided username and unique admin PIN.
     * @param userName the managers username
     * @param adminPIN the unique ID for login purpose 
     */
    public Manager(String userName, int adminPIN) 
    {
        super(userName);
        this.adminPIN = adminPIN;
        ordersFulfilledCount = 0;
    }

    /**
     * This method outputs a personalized welcome message for managers.
     */
    @Override
    public String welcomeMessage() {
        return "Welcome Manager " + this.userName + "!";
    }

    /**
     * This methhod basically verifies that the input PIN (unique ID) matches the managers stored admin PIN
     * @param inputPIN the PIN entered by manager during login
     * @return boolean value true or false if pin matches the one stored in the system.
     */
    public boolean verifyPIN(int inputPIN) 
    {
        return inputPIN == adminPIN;
    }

    /**
     * The purpose of this method is to delete a manager from the database.
     * @param db the manager part of the system currently. 
     */
    @Override
    public void deleteUser(Database db) {
        try {
            System.out.println("Manager: " + userName + " has been deleted");
            db.removeManagerByUsername(userName);
        } catch (Exceptions.MissingUserException e) {
            System.out.println("Delete failed: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Delete failed: unexpected error.");
        }
    }

    /**
     * This method is important because it processes the most recent order in the database.
     * The method retrieves the most recent order, decreases the inventory stock, makes updates to revenue, 
     * removes the processed order from active orders, and also records any completed order into the order history to keep
     * track of what purchases have been made before.
     * @param inv is the Inventory instance which is utilised to make the updates to the stock
     * @param db is the instance from Database where orders and revenue are lodged and stored
     * @param oc is an instance of OrderCheckout which checks any active orders exist
     */
    @Override
    public void processOrder(Inventory inv, Database db, OrderCheckout oc) {
        if (oc != null && !oc.getOrderItems().isEmpty()) {
            System.out.println("Cannot begin processing — an active checkout still contains items.");
            System.out.println("Please have the customer complete or cancel their checkout first.");
            return;
        }

        Order currentOrder = db.getMostRecentOrder();
        if (currentOrder == null) {
            System.out.println("No orders to process.");
            return;
        }

        for (Map.Entry<FoodItem, Integer> stockInOrder : currentOrder.getFinalOrder().entrySet()) {
            FoodItem item = stockInOrder.getKey();
            int quantity = stockInOrder.getValue();
            inv.decreaseStock(item.getName(), quantity);
        }

        db.updateRevenue(currentOrder.getFinalPrice());
        db.removeOrder(currentOrder.getOrderID());
        db.recordOrderHistory(getUserName(), currentOrder);
        ordersFulfilledCount++;

        System.out.println("Processed order #" + currentOrder.getOrderID() + " by manager " + getUserName());
    }

    /**
     * This method changes the price of items in the catalog
     * @param itemName food item whose price needs to be changed
     * @param newPrice the new price that needs to be allocated to the food item
     * @param db the instance of Database used for the catalog updates
     */
    public void changePrice(String itemName, double newPrice, Database db)
    {
        if(newPrice < 1.00 || newPrice > 100.00)
        {
            System.out.println("Incorrect price allocation. Please ensure the price is between $1.00 and $100.00");
            return;
        }
        try {
            db.updateItemPrice(itemName, newPrice);
            System.out.println("Yayy, price update for " + itemName + " new price is $" + String.format("%.2f", newPrice));
        } catch (Exception e) {
            System.out.println("Oops, there was an error updating the price: " + e.getMessage());
        }
    }

    /**
     * This method increases the stock of a food item.
     * @param foodItem the food item
     * @param addAmt the amount by which stock needs to be incremented
     * @param inv instance of Inventory used to make changes to the stock
     */
    public void increaseStock(String foodItem, int addAmt, Inventory inv)
    {
        if(addAmt <= 0 || addAmt > 100)
        {
            System.out.println("Invalid value. Please ensure value is between 1 and 100");
            return;
        }
        inv.increaseStock(foodItem, addAmt);
        System.out.println("Stock for " + foodItem + " increased by " + addAmt + " units.");
    }
}
