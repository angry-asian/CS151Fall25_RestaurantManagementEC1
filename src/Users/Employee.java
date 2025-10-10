package Users;

public class Employee extends User 
{
    private String employeeID;
    private String role;

    public Employee(String userName, String phoneNumber, String employeeID, String role) {
        super(userName, phoneNumber);
        this.employeeID = employeeID;
        this.role = role;
    }

    public String getEmployeeID() 
    {
        return employeeID;
    }


    public String getRole() 
    {
        return role;
    }

    @Override
    public void welcomeMessage() 
    {
        System.out.println("Welcome, " + getName() + "! Role: " + role + "  ID: " + employeeID);
    }
    
    // @Override
    // public void createUser() {
    //     // implement
    // }

    // @Override
    // public void processOrder() {
    //     // implement
    // }

    // private void takeOrder() {
    //     // implement
    // }

    // private void viewSchedule() {
    //     // implement
    // }
    
}
