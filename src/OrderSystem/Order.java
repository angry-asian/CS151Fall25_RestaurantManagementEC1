package OrderSystem;

public class Order 
{
    private String customer;        
    //private List<Food> items;              
    private String status;   
    private String totalPrice;

    public Order(String customer) 
    {
        this.customer = customer;
        //this.items = new ArrayList<>();
        this.status = "Processing"; 
    }

}
