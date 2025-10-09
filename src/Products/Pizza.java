package Products;

public class Pizza extends Food implements Allergy {
    public Pizza() {
        super();
        this.foodName = "Pizza";
        this.price = pizzaPrice;
        this.calories = 800;
        this.description = "A delicious cheese pizza with a crispy crust.";
    }
    public void allergyWarning(){
        System.out.println();
        System.out.println("Contains gluten and dairy.");
        System.out.println();
    }
    public void foodAltercation(){
        System.out.println();
        System.out.println("Altering pizza to be gluten-free and dairy-free.");
        this.price += alterationPrice;
        this.calories += alterationCalories;
        System.out.println();
    }
}
