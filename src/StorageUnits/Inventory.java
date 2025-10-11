package StorageUnits;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;

public class Inventory implements Storage {
    private static Map<String, Integer> stock = new HashMap<>();

    public Inventory(TreeSet<FoodItem> catalog) {
        initializeStock(catalog);
        restock();
    }
    private void initializeStock(TreeSet<FoodItem> catalog){
        for(FoodItem item: catalog){
            stock.put(item.getName(), 0);
        }
    }
    @Override
    public void displayStorageInfo(){
        System.out.println("Current Stock count is: ");
        for (String key : stock.keySet()) {
            System.out.println(key + ": " + stock.get(key));
        }
    }
    public void restock(){
        for (String key : stock.keySet()) {
            stock.put(key, stock.get(key) + 10);
        }
        System.out.println("Restocked food item by a count of 10");
    }
    public void stockClearAll(){
        for (String key : stock.keySet()) {
            stock.put(key, 0);
        }
        System.out.println("All Stock entirely cleared");
    }

    public void stockClear(String key){ 
        if (!stock.containsKey(key))
        {
            System.out.println("Item " + key + "does not exist.");
            return;
        }
        else{
            stock.put(key, 0);
            System.out.println(key + " Stock entirely cleared");
        }
    }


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
