import java.util.ArrayList;
import java.util.List;

class Order 
{
    private String customer;                 
    private List<String> products;           
    private String status;   

    public Order(String customer) 
    {
        this.customer = customer;
        this.products = new ArrayList<>();
        this.status = "Processing"; 
    }
}

public class Main  
{
    public static void main(String[] args) 
    {
        Order order = new Order("Nam Nguyen");
    }
}