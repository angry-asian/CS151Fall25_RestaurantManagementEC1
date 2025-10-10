package Users;


public class Manager extends User 
{
    private int adminPIN;

    public Manager(String name, String phoneNumber, int adminPIN) 
    {
        super(name, phoneNumber);
        this.adminPIN = adminPIN;
    }

    @Override
    public String welcomeMessage() 
    {
        return "Welcome Manager " + getName() + "!";
    }

    public boolean verifyPIN(int inputPIN) 
    {
        return this.adminPIN == inputPIN;
    }
}
