package Users;
public abstract class User {

    private String name;
    private String phoneNumber;

  
    public User(String name, String phoneNumber)
    {
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    public String welcomeMessage()
    {
        return "Welcome " + name + "!";
    }


    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getName() {
        return name;
    }

}