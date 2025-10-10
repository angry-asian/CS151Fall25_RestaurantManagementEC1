package Users;
public class Customer extends User {

    private int orderCount;


    public Customer(String name) 
    {
        super(name);
        this.orderCount = 0;
    }

    public boolean isReturningCustomer() 
    {
        return orderCount > 0;
    }

    @Override
    public String welcomeMessage() 
    {
        if(orderCount > 0)
        {
            return("Welcome Back " + this.userName + "!" + " You have placed " + orderCount + " orders with us.");
        }
        else
        {
            return("Welcome " + this.userName + "!");
        }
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
