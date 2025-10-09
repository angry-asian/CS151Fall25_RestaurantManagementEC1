//this is the admin class for like the login
import java.util.*;

public class Admin {
    private String adminUsername;
    private String adminUniqueID;

    public Admin(String name, String code)
    {
        this.adminUsername = name;
        this.adminUniqueID = code;
    }

    public boolean login(String username, String passcode)
    {
        return this.adminUsername.equals(username) && this.adminUniqueID.equals(passcode);
    }

    public void addNewProd()
    {
        System.out.println("Adding the product into inventory");

    }

    public void removeProd()
    {
        System.out.println("Removing the new product");
    }
    
}
