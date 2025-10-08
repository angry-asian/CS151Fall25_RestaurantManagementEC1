package Products;

public class Food {
    private String productIDVal;
    private String productName;
    private double productPrice;
    private int productQuantity;
    private String productDescription;

    public Food(String productID, String name, double price, int quantity, String description)
    {
        productIDVal = productID;
        productName = name;
        productPrice = price;
        productQuantity = quantity;
        productDescription = description;
    }

    public void setProductID(String prodID)
    {
        productIDVal = prodID;
    }

    public String getProductID()
    {
        return productIDVal;
    }

    public void setName(String prodName)
    {
        productName = prodName;
    }

    public String getName()
    {
        return productName;
    }

    public void setProductPrice(double prodPrice)
    {
        if (prodPrice>=0)
        {
            productPrice = prodPrice;
        }
        else{
            System.out.println("Please enter a valid number as price cannot be a negative value");
    
        }
    }

    public double getProductPrice()
    {
        return productPrice;
    }

    public void setProductQuantity(int prodQuantity)
    {
        if(prodQuantity >= 0)
        {
            productQuantity = prodQuantity;
        }
        else{
            System.out.println("Product Quantity cannot be a negative value, please enter a positive value");
        }
    }

    public void setProductDescription(String prodDescription)
    {
        productDescription = prodDescription;
    }

    public String getProductDescription()
    {
        return productDescription;
    }

    public boolean productAvailable()
    {
        if(productQuantity>0)
        {
            System.out.print("There is stock");
            return true;    
        }
        else{
            System.out.print("There is no stock");
            return false;
        }
    }


    public void stockReduction(int reductionAmt)
    {
        if(reductionAmt > 0 && reductionAmt <= productQuantity)
        {
            System.out.print("There is stock of the product");
            productQuantity = productQuantity - reductionAmt;
        }
        else{
            System.out.println("No sufficient stock, amount is greater than stock left");
        }
    }

    public void stockIncrement(int additionAmt)
    {
        if(additionAmt > 0)
        {
            System.out.print("Great so we are adding more stock!");
            productQuantity = productQuantity + additionAmt;
        }
    }

    // a metjod which would allow us to update the product name incase needed
    public void newProdDescription(String descrip)
    {
        productDescription += descrip;
    }

    public void priceUpdate(double updatedPrice)
    {
        setProductPrice(updatedPrice);
    }

    public void discount(double perc)
    {
        return price - (price*perc/100);
    }
     
    public String detailsProduct()
    {
        return "Product Name " + productName + "Product ID" + productIDVal + "Price $" + productPrice;
    }
}
