package OrderSystem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;


public final class OrderCheckout {
    private float tempTotalCost; // before tax, will be sent to revenue
    private float tempFinalCost; // implement tax function, only show to customer user UI
    private Map<String, Integer> tempOrder = new HashMap<>(); // temporary list of what customer wants to purchase
    private Map<String, Float> tempPrice = new HashMap<>(); 

    public OrderCheckout(){

    }
    private void prepOrder(){
        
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
    private void cancelOrder(){
        
    }
    @Override
    public String toString()
    {
        return "IDK, bomboclat"; // temporary
    }

}

