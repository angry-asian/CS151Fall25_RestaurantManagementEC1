package Users;

import OrderSystem.OrderCheckout;
import StorageUnits.Database;
import StorageUnits.Inventory;

/**
 * The main purpose of the absract User class is to serve as a base class for
 * the different types of users in the food ordering system. The subclasses would be
 * Customer and Manager
 */
public abstract class User {

    public String userName;

    /**
     * No arguments constructor 
     */
    public User() {
    }

    /**
     * This constructor takes one parameter of the name of the user
     * @param userName the name of the user
     */
    public User(String userName) {
        this.userName = userName;
    }

    /**
     * This method sets the users name in the system
     * @param userName the name of the user
     */
    public void setUserName(String userName) {
        this.userName = userName;
    }

    /**
     * This method returns the users name
     * @return the name of the user
     */
    public String getUserName() {
        return userName;
    }

    // abstract method 
    abstract public void deleteUser(Database db);

    // abstract method 
    abstract public void processOrder(Inventory inv, Database db, OrderCheckout oc);

    /**
     * This method outputs a personalized welcome message for the user 
     * @return a message for the user
     */
    public String welcomeMessage() {
        return "Welcome, " + this.userName + "!";
    }
}
