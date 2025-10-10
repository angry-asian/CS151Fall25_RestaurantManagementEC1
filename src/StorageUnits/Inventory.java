package StorageUnits;

import java.util.HashMap;
import java.util.Map;

import OrderSystem.Order;
import Users.Customer;
import Users.Manager;

public final class Inventory implements Storage {
    private static Map<String, Integer> stock = new HashMap<>();
    private int stockVal;

    public Inventory() {
        stock.put("PBJ", 0);
        stock.put("Pizza", 0);
        stock.put("Steak", 0);
        stock.put("Salad", 0);
    }
   
    public void displayStorageInfo(){
        System.out.println("So the Current Stock Count is: " + stockVal);
        
    }
    public void dailyRestock(){
        for (String key : stock.keySet()) {
            stock.put(key, stock.get(key) + 10);
        }
        System.out.println("Restocked food item by a count of 10");
    }
    public void stockClearAll(){
        stock.put("PBJ", 0);
        stock.put("Pizza", 0);
        stock.put("Steak", 0);
        stock.put("Salad", 0);  
    }
    public void stockClear(){
        stockVal = 0;
        System.out.println("Stock entirely cleared");
    }


    public void decreaseStock(String item, int amount){
        stockVal = stockVal - amount;
        if(stockVal < 0){
            stockVal = 0;
        }
        System.out.println("Decreased the stock " + item + "by" + amount);
    }

    public void increaseStock(int itemID, int addAmount)
    {
        stockVal = stockVal + addAmount;
        System.out.println("Increase stock by " + addAmount);
    }
}
