package Users;

import OrderSystem.OrderCheckout;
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

    abstract public boolean deleteUser(Database db);
    abstract public void processOrder(Inventory inv, Database db, OrderCheckout oc);

    public String welcomeMessage(){
        return "Welcome, " + this.userName + "!";
    }
}
