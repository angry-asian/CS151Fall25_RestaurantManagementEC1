package StorageUnits;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;

/**
 * The Inventory class is responsible for the stock management.
 * It includes increasing, decreasing, adding and removing stocks. 
 */
public class Inventory implements Storage {
    // Map that stores the food item names and the quantity
    private static Map<String, Integer> stock = new HashMap<>();

    /**
     * Constructs an instance from a catalog of food items
     * @param catalog a sorted set of food objects 
     */
    public Inventory(TreeSet<FoodItem> catalog) {
        initializeStock(catalog);
        restock();
    }

    /**
     * This method initializes stocks for all items part of the catalog to zero.
     * @param catalog a sorted set of food objects 
     */
    private void initializeStock(TreeSet<FoodItem> catalog) {
        for (FoodItem item : catalog) {
            stock.put(item.getName(), 0);
        }
    }
    
    /**
     * This method outputs the current stock quantity of food items in the inventory
     */
    @Override
    public void displayStorageInfo() {
        System.out.println("Current Stock count is: ");
        for (String key : stock.keySet()) {
            System.out.println(key + ": " + stock.get(key));
        }
    }

    /**
     * This method restocks all food items by incrementing their quantities by 10
     */
    public void restock() {
        for (String key : stock.keySet()) {
            stock.put(key, stock.get(key) + 10);
        }
    }

    /**
     * This method clears the stocks of all food items in the inventory
     */
    public void stockClearAll() {
        for (String key : stock.keySet()) {
            stock.put(key, 0);
        }
        System.out.println("All Stock entirely cleared");
    }

    /**
     * This method clears the stock of a single specific food item
     * @param key name of food item to clear
     */
    public void stockClear(String key) {
        if (!stock.containsKey(key)) {
            System.out.println("Item " + key + "does not exist.");
            return;
        } else {
            stock.put(key, 0);
            System.out.println(key + " Stock entirely cleared");
        }
    }

    /**
     * Increases the stock of a food item by a specific mentioned amount
     * @param item the food item whose quantity needs to be increased
     * @param addAmount the amount to increase of a food item
     */
    public void increaseStock(String item, int addAmount) {
        int current = 0;
        if (stock.containsKey(item)) {
            current = stock.get(item);
        }
        stock.put(item, current + addAmount);
        //System.out.println("Increased " + item + "stock by " + addAmount);
    }

    /**
     * This method reduces the quantity, stock of a food item
     * @param item the food items whose quantity needs to be reduced
     * @param amountDec the amount by which to reduce the quantity
     */
    public void decreaseStock(String item, int amountDec) {
        if (!stock.containsKey(item)) {
            System.out.println("Item " + item + "does not exist.");
            return;
        }
        int current = stock.get(item);
        if (current - amountDec < 0) {
            System.out.println("Not enough stock for " + item);
            return;
        }

        stock.put(item, current - amountDec);
        //System.out.println("Decreased " + item + "stock by " + amountDec);
    }

    /**
     * This method return the current stock of a specific food item
     * @param item food item 
     * @return current stock of the specified food item
     */
    public int getStock(String item) {
        if (stock.containsKey(item)) {
            return stock.get(item);
        }
        return 0;
    }

}
