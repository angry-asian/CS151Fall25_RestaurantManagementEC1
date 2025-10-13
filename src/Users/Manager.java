package Users;

import OrderSystem.Order;
import OrderSystem.OrderCheckout;
import StorageUnits.Database;
import StorageUnits.FoodItem;
import StorageUnits.Inventory;
import java.util.Map;


public class Manager extends User 
{
    private int adminPIN;
    private int ordersFulfilledCount;

    public Manager(String userName, int adminPIN) 
    {
        super(userName);
        this.adminPIN = adminPIN;
        ordersFulfilledCount = 0;
    }

    @Override
    public String welcomeMessage() 
    {
        return "Welcome Manager " + this.userName + "!";
    }

    public boolean verifyPIN(int inputPIN) 
    {
        return inputPIN == adminPIN;
    }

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
        for (Map.Entry<FoodItem, Integer> stockInOrder : currentOrder.getFinalOrder().entrySet()){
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


    public void changePrice(String itemName, double newPrice, Database db)
    {
        if(newPrice < 1.00 || newPrice>100.00)
        {
            System.out.println("Incorrect price allocation. Please ensure the price is between $1.00 and $100.00");
            return;
        }
        try{
            db.updateItemPrice(itemName,newPrice);
            System.out.println("Yayy, price update for " + itemName + " new price is $" + newPrice);
        }
        catch (Exception e)
        {
            System.out.println("Oops, there was an error updating the price: " + e.getMessage());
        }
    }

    public void increaseStock(String foodItem, int addAmt, Inventory inv)
    {
        if(addAmt <=0 || addAmt>100)
        {
            System.out.println("Invalid value. Please ensure value is between 1 and 100");
            return;
        }
        inv.increaseStock(foodItem,addAmt);
    }
}
