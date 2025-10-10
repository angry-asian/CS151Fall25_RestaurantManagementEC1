package OrderSystem;

import java.util.ArrayList;
import java.util.List;


public class Order 
{
    private static int nextIdVal = 1;
    private int orderID;

    public Order(){
        this.orderID = nextIdVal++;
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
