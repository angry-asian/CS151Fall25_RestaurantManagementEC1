package Users;
public class Customer extends User {

    private int orderCount;


    public Customer(String name, String phoneNumber) 
    {
        super(name, phoneNumber);
        this.orderCount = 0;
    }


    public Customer(String name, String phoneNumber, int orderCount) 
    {
        super(name, phoneNumber);
        this.orderCount = orderCount;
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
            return("Welcome Back " + getName() + "!" + " You have placed " + orderCount + " orders with us.");
        }
        else
        {
            return("Welcome " + getName() + "!");
        }
    }





}
