package OrderSystem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class Order 
{
    private static int nextIdVal = 1;
    private float finalPrice;
    private String customerName;
    private Map<String, Integer> finalOrder = new HashMap<>();
    private int orderID;


    public Order(float finalPrice, String customerName, Map<String, Integer> finalOrder){
        this.orderID = nextIdVal++;
        this.finalPrice = finalPrice;
        this.customerName = customerName;
        this.finalOrder = finalOrder;
    }

    public int getOrderID()
    {
        return orderID;
    }

    @Override
    public String toString()
    {
        return "Order[ID=" + orderID + "]";
    }
}
