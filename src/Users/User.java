package Users;

public abstract class User {
    public String userName;
    protected int userID;

    public User(){}

    public User(String userName, int userID) {
        this.userID = userID;
        this.userName = userName;
    }
    public String welcomeMessage(){
        return "Welcome, " + this.userName + "!";
    }
}
