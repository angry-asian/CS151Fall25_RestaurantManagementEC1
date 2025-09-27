import java.util.ArrayList;
import java.util.Iterator;

public class ShoppingCart extends ArrayList<Products> {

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

    public void addItem(Products newest) {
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
        Iterator<Products> orderList = iterator();
        boolean productFound = false;
        Products currProd = null;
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

    public void removeAllOfItem(Products p) {
        if(contains(p)) {
            remove(p);
        }
        else {
            System.out.println("Product not in cart"); // Need to replace with custom exception
        }
    }

    public void removeQuantity(Products p) {
        if(contains(p)) {
            
        }
        else {
            System.out.println("Product not in cart"); // Need to replace with custom exception
        }
    }
}
