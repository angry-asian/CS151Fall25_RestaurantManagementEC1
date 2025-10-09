package OrderSystem;

import java.util.ArrayList;
import java.util.List;
import Products.Food;

public class Order 
{
    private String customer;        
    private List<Food> items;              
    private String status;   
    private String totalPrice;

    public Order(String customer) 
    {
        this.customer = customer;
        this.items = new ArrayList<>();
        this.status = "Processing"; 
    }

}
