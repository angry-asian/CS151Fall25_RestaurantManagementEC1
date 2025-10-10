package Users;
public class Customer extends User {

    private int orderCount;


    public Customer(String userName, String phoneNumber) 
    {
        super(userName, phoneNumber);
        this.orderCount = 0;
    }

    @Override
    public void welcomeMessage() 
    {
        System.out.println("Welcome, " + getName() + "! You placed: " + orderCount + " orders.");
    }

}
