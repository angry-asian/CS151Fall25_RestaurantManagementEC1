package Users;
public class Customer extends User {

    private int orderCount;


    public Customer(String userName, String phoneNumber) 
    {
        super(userName, phoneNumber);
        this.orderCount = 0;
    }
    @Override
    public void createUser() {
        // implement

    }

    @Override
    public void processOrder() {
        // implement

    }

    private void cancelOrder(){
        // implement
    }
    
    private void addPhoneNum(){
        // implement
    }
}
