package OrderSystem;
import java.util.ArrayList;
import java.util.List;

public class Order 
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

    public void addProduct(String product) 
    {
        products.add(product);
    }

    public void removeProduct(String product) 
    {
        products.remove(product);
    }

    public List<String> getProducts() 
    {
        return products;
    }

    public String getStatus() 
    {
        return status;
    }


    public void setStatus(String status) 
    {
        this.status = status;
    }

    public void disPlayOrderDetails() 
    {
        System.out.println("Customer: " + customer);
        System.out.println("Products: " + products);
        System.out.println("Status: " + status);
    }

    public static void main(String[] args) 
    {
        Order order = new Order("Nam Nguyen");
        order.addProduct("Jacket");
        order.addProduct("Wallet");
        order.disPlayOrderDetails();
        System.out.println("\n");

        order.removeProduct("Wallet");
        order.setStatus("Shipped");
        order.disPlayOrderDetails();
    }
}
