package StorageUnits;

import java.util.HashMap;
import java.util.Map;

import OrderSystem.Order;
import Users.Customer;
import Users.Manager;

public final class Inventory implements Storage {
    private static Map<String, Integer> stock = new HashMap<>();

    public Inventory() {
        stock.put("PBJ", 0);
        stock.put("Pizza", 0);
        stock.put("Steak", 0);
        stock.put("Salad", 0);
    }
    @Override
    public void displayStorageInfo(){
        
    }
    private void dailyRestock(){
        // implement
    }
    private void stockClearAll(){
        stock.put("PBJ", 0);
        stock.put("Pizza", 0);
        stock.put("Steak", 0);
        stock.put("Salad", 0);  
    }
    private void stockClear(){
        // implement
    }

    private void decreaseStock(){
        // implement
    }
}
