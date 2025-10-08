package OrderSystem;
import java.util.ArrayList;
import java.util.Iterator;

import Products.Food;

public class ShoppingCart extends ArrayList<Food> {

    public boolean equals(Object o) {
        if(o instanceof ShoppingCart) {
            ShoppingCart otherCart = (ShoppingCart)o;
            if(otherCart.size() == size()) {
                boolean allSame = true;
                for(int i = 0; i < size(); i++) {
                    if(!(otherCart.get(i).equals(get(i)))) {
                        allSame = false;
                    }
                }
                if(allSame) {
                    return true;
                }
            }
        }
        return false;
    }

    public void addItem(Food newest) {
        add(newest);
    }

    // Sums up the price and quantity of each product to get total cost of the 
    // items in the cart
    public void totalCartCost() {
        // TO IMPLEMENT
    }

    // Print Product name, id, price, and quantity (Implement with iterator)
    public String getFullOrder() {
        return toString();
    }

    public void removeAllOfItem(String productName) {
        Iterator<Food> orderList = iterator();
        boolean productFound = false;
        Food currProd = null;
        while(orderList.hasNext() && !productFound) {
            currProd = orderList.next();
            if(currProd.getName().equals(productName)) {
                productFound = true;
            }
        }
        if(orderList.hasNext()) {
            remove(currProd);
        }
        else {
            System.out.println("Product not in cart"); // Need to replace with custom exception
        }
    }

    public void removeAllOfItem(Food p) {
        if(contains(p)) {
            remove(p);
        }
        else {
            System.out.println("Product not in cart"); // Need to replace with custom exception
        }
    }

    public void removeQuantity(Food p) {
        if(contains(p)) {
            
        }
        else {
            System.out.println("Product not in cart"); // Need to replace with custom exception
        }
    }
}
