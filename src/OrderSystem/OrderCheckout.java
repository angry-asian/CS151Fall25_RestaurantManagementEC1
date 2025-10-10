package OrderSystem;
import java.util.ArrayList;
import java.util.Iterator;


public final class OrderCheckout {
    private Order order;

    public OrderCheckout(Order order){
        this.order = order;
    }
    private void prepOrder(){
        System.out.println("Creating your order " + order.getOrderID());
    }
    private float foodAlter(){
        return 0.0f;
    }
    private float afterTaxPrice(){
        return 0.0f;
    }
    private float addDiscount(){
        return 0.0f;
    }
}

