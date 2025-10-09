package Products;

public class Food {
    static float pbjPrice = 4.99f;
    static float pizzaPrice = 8.99f;
    static float saladPrice = 5.99f;
    static float steakPrice = 12.99f;

    static int pbjCalories = 300;
    static int pizzaCalories = 700;
    static int saladCalories = 150;
    static int steakCalories = 1000;

    String foodName;
    double price;
    int calories;
    String description;
    private String specialRequest;

    public Food(){
        this.foodName = "";
        this.price = 0.0;
        this.calories = 0;
        this.description = "";
        this.specialRequest = "N/A";
    }
    public void allergyWarning() {
        System.out.println("\nNo Risk of Allergies.");
        System.out.println();
    }
    public void foodAltercation() {
        System.out.println("\nFood Altercation Not Available.");
        System.out.println();
    }
    public void displayFoodDetails() {
        System.out.println("\nFood Name: " + foodName);
        System.out.println("Price: $" + price);
        System.out.println("Calories: " + calories + " kcal");
        System.out.println("Description: " + description);
        System.out.println("Special Request: " + specialRequest);
        System.out.println();
    }
}
