package StorageUnits;

public class FoodItem {
    private String name;
    private String description;
    private double price; 

    public FoodItem(String newName, String newDesc, double newPrice) {
        name = newName;
        description = newDesc;
        price = newPrice;
    }

    public String toString(){
        return nameAndCost() + "\n\t\t" + description;
    }

    public String nameAndCost() {
        return "   " + name + "\t\t\t" + ((Double)price).toString();
    }

    public String getDescription() {
        return description;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void updateDescription(String description) {
        this.description = description;
    }

    public void updateName(String name) {
        this.name = name;
    }

    public void updatePrice(double price) {
        this.price = price;
    }
}
