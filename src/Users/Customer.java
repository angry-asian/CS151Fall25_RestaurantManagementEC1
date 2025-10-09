package Users;

public class Customer extends User {
    private int orderCount;
    public Customer(String userName, int userID) {
        super(userName, userID);
        this.orderCount = 0;
    }
    public boolean isReturningCustomer(){
        return this.orderCount > 0;
    }

}
