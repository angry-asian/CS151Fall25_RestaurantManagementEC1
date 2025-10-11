package Users;
import StorageUnits.Database; 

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

    public abstract boolean deleteUser(Database db);


    abstract public void processOrder();
    

    public String welcomeMessage(){
        return "Welcome, " + this.userName + "!";
    }
}
