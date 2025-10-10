package Users;

import StorageUnits.Inventory;

public class Manager extends User 
{

    private int managerPin;

    public Manager(String userName, String phoneNumber, int managerPin) {
        super(userName, phoneNumber);
        this.managerPin = managerPin;
    }

    public boolean verifyPIN(int inputPIN) {
        return this.managerPin  == inputPIN;
    }

    @Override
    public void welcomeMessage()
    {
        System.out.println("Welcome Manager, " + getName() + "!");
    }

    public boolean increaseStock(Inventory inv, String foodType, int amount) {
        return true;
    }



    // @Override
    // public void createUser() {
    //     // implement
        
    // }

    // @Override
    // public void processOrder() {
    //     // implement
        
    // }

    // private void changePrice() {
    //     // implement
    // }

    // private void increaseStock() {
    //     // implement
    // }
}