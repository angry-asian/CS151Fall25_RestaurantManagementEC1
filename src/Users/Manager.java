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
        System.out.println("Manager account created for: " + getUserName());
    }
    @Override
    public void processOrder() {
        System.out.println("Manager " + getUserName() + " is overseeing the order processing");
    }

    @Override
    public String toString()
    {
        return "Manager[Name= " + getUserName() + ", Admin Pin= " + adminPIN + "]";
    }
}
