package StorageUnits;

import java.util.HashMap;
import java.util.Map;

import OrderSystem.Order;
import Users.Customer;
import Users.Manager;

public class Inventory implements Storage {
    private static Map<String, Integer> stock = new HashMap<>();
    private int stockVal;

    public Inventory() {
        initializeStock();
        dailyRestock();
    }
    private void initializeStock(){
        stock.put("PBJ", 0);
        stock.put("Pizza", 0);
        stock.put("Steak", 0);
        stock.put("Salad", 0);
    }
    @Override
    public void displayStorageInfo(){
        System.out.println("Current Stock count is: " + stockVal);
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


    /** 
    public void stockClear(){
        stockVal = 0;
        System.out.println("Stock entirely cleared");
    }
    */

    public void increaseStock(String item, int addAmount)
    {
        int current = 0;
        if(stock.containsKey(item))
        {
            current = stock.get(item);
        }
        stock.put(item,current+addAmount);
        //System.out.println("Increased " + item + "stock by " + addAmount);
    }

    public void decreaseStock(String item, int amountDec){
        if (!stock.containsKey(item))
        {
            System.out.println("Item " + item + "does not exist.");
            return;
        }
        int current = stock.get(item);
        if(current - amountDec < 0)
        {
            System.out.println("Not enough stock for " + item);
            return;
        }

        stock.put(item, current-amountDec);
        //System.out.println("Decreased " + item + "stock by " + amountDec);
    }

    public int getStock(String item)
    {
        if(stock.containsKey(item))
        {
            return stock.get(item);
        }
        return 0;
    }

}
