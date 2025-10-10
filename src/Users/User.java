package Users;

import OrderSystem.Order;
import StorageUnits.Database;
import StorageUnits.Inventory;

public abstract class User {
    public String userName;
    protected int userID;

    public User() {}

    public User(String userName) {
        this.userName = userName;
    }

    public void setUserName(String userName)
    {
        this.userName = userName;
    }

    public String getUserName()
    {
        return userName;
    }

    abstract public void createUser();
    abstract public void processOrder();

    public String welcomeMessage(){
        return "Welcome, " + this.userName + "!";
    }

    public void processOrder(Order order, Inventory inv, Database db) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'processOrder'");
    }
}
