package Users;

import Inventory.Inventory;
import Products.Food;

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
        return true; // placeholder 
    }
    public void changePrice(Food f, double newPrice) {
        System.out.println("placeholder");
    }

}
