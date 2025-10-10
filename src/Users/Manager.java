package Users;


public class Manager extends User 
{
    private int adminPIN;

    public Manager(String userName, int adminPIN) 
    {
        super(userName);
        this.adminPIN = adminPIN;
    }

    @Override
    public String welcomeMessage() 
    {
        return "Welcome Manager " + this.userName + "!";
    }

    public boolean verifyPIN(int inputPIN) 
    {
        return this.adminPIN == inputPIN;
    }
    @Override
    public void createUser() {
        // implement
    }
    @Override
    public void processOrder() {
        // implement
    }
}
