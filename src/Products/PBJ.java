package Products;

public class PBJ extends Food implements Allergy {
    public PBJ() {
        super();

    }
    public void allergyWarning(){
        System.out.println("Contains peanuts and gluten.");
        System.out.println();
    }
    public void foodAltercation(){
        System.out.println("Altering PBJ sandwich to be gluten-free and nut-free.");
        System.out.println();
    }
}
