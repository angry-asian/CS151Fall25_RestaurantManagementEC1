package Users;
public class Customer extends User {

    private String phone;
    private int orderCount;


    public Customer(String name, String phoneNum) 
    {
        super(name);
        this.phone = phoneNum;
        this.orderCount = 0;

    }

    public String getPhoneNumber()
    {
        return phone;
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
