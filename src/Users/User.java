package Users;

public abstract class User {
    public String userName;
    protected int userID;

    public User(){}

    public User(String userName) {
        this.userName = userName;
    }
    public String welcomeMessage(){
        return "Welcome, " + this.userName + "!";
    }
    abstract public void createUser();
    abstract public void processOrder();
}
