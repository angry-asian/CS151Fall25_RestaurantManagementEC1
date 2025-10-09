package Inventory;

import java.util.HashMap;
import java.util.Map;

public final class Inventory {
    private Map<String, Integer> stock = new HashMap<>();
    public Inventory() {
        stock.put("PBJ", 0);
        stock.put("Pizza", 0);
        stock.put("Steak", 0);
        stock.put("Salad", 0);
    }
    public void displayMenu(){
        
    }
}
