import java.util.ArrayList;
import java.util.Iterator;

public class ShoppingCart {
    private ArrayList<Products> orders;

    public void addItem(Products newest) {
        orders.add(newest);
    }

    // Print Product name, id, price, and quantity (Implement with iterator)
    public String getFullOrder() {
        return orders.toString();
    }

    public void removeAllOfItem(String productName) {
        Iterator<Products> orderList = orders.iterator();
        boolean productFound = false;
        Products currProd = null;
        while(orderList.hasNext() && !productFound) {
            currProd = orderList.next();
            if(currProd.getName().equals(productName)) {
                productFound = true;
            }
        }
        if(orderList.hasNext()) {
            orders.remove(currProd);
        }
        else {
            System.out.println("Product not in cart"); // Need to replace with custom exception
        }
    }
}
