package Users;

import StorageUnits.Inventory;

public class Admin extends User {
    private int adminPIN;

    public Admin(String userName, int userID, int adminPIN) {
        super(userName, userID);
        this.adminPIN = adminPIN;
    }
    public boolean verifyPIN(int inputPIN) {
        return this.adminPIN == inputPIN;
    }
    public boolean increaseStock(Inventory inv, String foodType, int amount) {
        System.out.println("Adding the product into inventory");
        return true; // placeholder 
    }

    @Override
    public void createUser() {
        // implement
        
    }

    @Override
    public void processOrder() {
        // implement
        
    }

    private void changePrice() {
        // implement
    }

    private void increaseStock() {
        // implement
    }
}