package Products;

public class Pizza extends Food implements Allergy {
    public Pizza() {
        super();
    }
    public void allergyWarning(){
        System.out.println("Contains gluten and dairy.");
    }
    public void foodAltercation(){
        System.out.println("Altering pizza to be gluten-free and dairy-free.");
    }
}
