package Users;
public class Customer extends User {

    private String email;
    private int orderCount;


    public Customer(String name, String email) 
    {
        super(name);
        this.email = email;
        this.orderCount = 0;

    }

    public String getEmail()
    {
        return email;
    }


    public boolean isReturningCustomer() 
    {
        return orderCount > 0;
    }

    public void incrementOrder()
    {
        orderCount++;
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
        incrementOrder();
    }  
    
}
