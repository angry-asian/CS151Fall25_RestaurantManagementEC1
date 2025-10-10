package Users;

import StorageUnits.Inventory;
import app.OrderSystem.Order;

public class Managed extends User {
    private int adminPIN;

    public Admin(String userName, String email, String password, int adminPIN) {
        super(userName, email, password);
        this.adminPIN = adminPIN;
    }
    public boolean verifyPIN(int inputPIN) {
        return this.adminPIN == inputPIN;
    }
    public boolean increaseStock(Inventory inv, String foodType, int amount) {
        System.out.println("Adding the product into inventory");
        return true; // placeholder 
    }

    public void welcomeMessage()
    {
        System.out.println("Welcome!!");
    }

    @Override
    public void createUser() {
        System.out.println("Admin account created for: "+ getUserName());
        
    }

    @Override
    public void processOrder() {
        System.out.println("Admin is making changes and approving an order");
        
    }

    private void changePrice(Order order, float newPrice) {
        order.setFinalPrice(newPrice);
        System.out.println("Order price updated, new value : $" + newPrice);
    }

    private void increaseStock() {
        // yet to implement
    }
}
