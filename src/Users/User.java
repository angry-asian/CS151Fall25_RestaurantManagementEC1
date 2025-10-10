package Users;
/**
 * The main idea behind the User Class is that it will be used to store and manage
 * the different attributes part of our project such as the name, email, and password
 * Also the User class would enable a person to basically login, logout and update their profile info.
 * 
 * We wanted to make something unique hence we as a team decided to implement two different
 * classes a Customer & a Admin user so that the login experience of those two Users is different.
 * 
 * To make the Admin class slightly distinct, a unique ID system is enforced so that only an Admin
 * can login as an Employee without a Customer trying to do a faulty login.
*/

public abstract class User {

    private String userId;
    private String userName;
    private String userEmail;
    private String userPassword;
    private boolean userLoggedIn;

    // Constructor
    public User(String uniqueCode, String name, String email, String password)
    {
        this.userId = uniqueCode;
        this.userName = name;
        this.userEmail = email;
        this.userId = password;
        this.userLoggedIn = false;
    }

    public User(String name, String email, String password)
    {
        this.userName = name;
        this.userEmail = email;
        this.userId = password;
        this.userLoggedIn = false;
    }

    //user login method
    public boolean userLogIn(String email, String password)
    {
        if(userEmail == null || password == null)
        {
            System.out.println("Sorry! Unsuccessful Login Attempt - Please ensure to use correct email & password");
            return false; // basically if the user enters a wrong email or passcode then they cant login
        }
        else{
            return true;
        }
    }
    
    //user logout method
    public void userLogOut()
    {
        if(userLoggedIn)
        {
            userLoggedIn = false;
            System.out.println("User: " + userName + "has successfully logged out");
            System.out.println("Thank you for visiting, see you soon!");
        }
        else{
            System.out.println("Oops! User isn't logged in");
        }
    }

    public void updateUserProfile(String name, String email)
    {
        if(userName!=null && !userName.isEmpty())
        {
            this.userName = name;
        }

        if(userEmail!=null && userEmail.contains("@"))
        {
            this.userEmail = email;
        }
        System.out.println("Yayy! profile update was successfull");
    }


    // so an abstract method
    public abstract void displayMenu();


    // ID setter method

    public void setUserId(String userCode)
    {
        this.userId = userCode;
    }
    
    // ID getter method
    public String getUserId()
    {
        return userId;
    }

    // username getter method
    public String getUserName()
    {
        return userName;
    }

    // username setter method
    public void setUserName(String name)
    {
        if(name == null || name.isEmpty() || name.contains("@"))
        {
            System.out.println("Error: Sorry, the name cannot be empty, enter valid info please!");
            return;
        }
        this.userName = name;
    }

    // username getter method
    public String getUserEmail()
    {
        return userEmail;
    }

    // username setter method
    public void setUserEmail(String email)
    {
        if(email==null || !email.contains("@"))
        {
            System.out.println("Error: Sorry, invalid email format, enter valid info please!");
        }
        this.userEmail = email;
    }

    public String getUserPassword()
    {
        return userPassword;
    }

    public void setPassword(String password)
    {
        if(password==null||password.length()<3)
        {
            System.out.println("Error: Password entry is wrong & cannot be less than 3 characters please");
            System.out.println("Failed!");
            return;
        }
        this.userPassword = password;
    }

    public boolean isLoggedIn(){
        return userLoggedIn;
    }
    
    @Override
    public String toString()
    {
        return "Welcome" + "UserID: " + userId + "Name: " + userName + "Email: " + userEmail + "LoggedIn: " + (isLoggedIn() ? "Yes" : "No");
    }

}
