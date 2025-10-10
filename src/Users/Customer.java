package Users;

public class Customer extends User {
    private int orderCount;
    public Customer(String userName, int userID) {
        super(userName, userID);
        this.orderCount = 0;
    }

    @Override
    public void displayMenu()
    {
        System.out.println("Browsing the products available");
        System.out.println("1.Find what you like");
        System.out.println("Add to cart and then checkout");
        System.out.println("Successfully Logout");
        // once inventory class is ready the product show here 
        // should output the menu to user to select the items they want to consume 
    }
    @Override
    public void createUser() {
        // implement

    }

    @Override
    public void processOrder() {
        System.out.println("Order placed successfully!!!");
        // implement

    }

    private void cancelOrder(){
        // implement
    }
    
    private void addPhoneNum(){
        // implement
    }
}
