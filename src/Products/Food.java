package Products;

public class Food {
    static float pbj = 4.99f;
    static float pizzaPrice = 8.99f;
    static float saladPrice = 5.99f;
    static float steakPrice = 12.99f;

    private String foodName;
    private double price;
    private int calories;
    private String description;
    private String specialRequest;
    public Food(){
        this.foodName = "";
        this.price = 0.0;
        this.calories = 0;
        this.description = "";
        this.specialRequest = "";
    }

}
