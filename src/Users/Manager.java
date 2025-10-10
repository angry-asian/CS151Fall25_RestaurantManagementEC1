package Users;

import java.util.Scanner;
import StorageUnits.Database;
import StorageUnits.Inventory;
import OrderSystem.Order;

public class Manager extends User 
{
    private int adminPIN;

    public Manager(String userName, int adminPIN) 
    {
        super(userName);
        this.adminPIN = adminPIN;
    }

    @Override
    public String welcomeMessage() 
    {
        return "Welcome Manager " + this.userName + "!";
    }

    public boolean verifyPIN(int inputPIN) 
    {
        return this.adminPIN == inputPIN;
    }
    @Override
    public void createUser() {
        Scanner scnr = new Scanner(System.in);
        System.out.print("Enter the manager name: ");
        String managerName = scnr.nextLine();
        
        System.out.println("Enter new Manager Unique PIN (should be an integer): ");
        int managerPIN = Integer.parseInt(scnr.nextLine());

        Database db = new Database();
        db.addManager(managerName, new Manager(managerName, managerPIN));

        System.out.println("New Manager " + managerName + " added successfully! Welcome ");
    }
    
    @Override
    public void processOrder(Order order, Inventory inv, Database db) {
        if(order==null)
        {
            System.out.println("No order is currently available to be processed");
            return;
        }

        Scanner scnr = new Scanner(System.in);
        System.out.println("Processing the order " + order);
        System.out.println("Do you want to confirm this order ? (yes/no)");
        String managerDecision = scnr.nextLine().trim().toLowerCase();

        if(managerDecision.equalsIgnoreCase("yes"))
        {
            System.out.println("Enter the total amount for the order: ");
            double total = Double.parseDouble(scnr.nextLine());
            if(total>0)
            {
                db.updateRevenue(total);
                System.out.println("Yayy! Order has been confirmed and revenue has been updated.");
            }
            else{
                System.out.println("Error! Invalid order amount.");
            }
        }
        else if(managerDecision.equals("no"))
        {
            System.out.println("OK! Order canceled and removed from the system ");
        }
        else
        {
            System.out.println("Oops! Invalid input. Please ensure to type 'yes' or 'no' ");
        }
    }

    public void changePrice(Database db)
    {
        Scanner scnr = new Scanner(System.in);
        System.out.println("Enter the food item name in order to change the price: ");
        String itemName = scnr.nextLine();

        System.out.println("Enter the new price: ");
        double newPrice = Double.parseDouble(scnr.nextLine());

        if(newPrice < 1.00 || newPrice>100.00)
        {
            System.out.println("Incorrect price allocation. Please ensure the price is between $1.00 and $100.00");
            return;
        }
        try{
            db.updateItemPrice(itemName,newPrice);
            System.out.println("Yayy, price update for " + itemName + " new price is $" + newPrice);
        }
        catch (Exception e)
        {
            System.out.println("Oops, there was an error updating the price: " + e.getMessage());
        }
    }

    public void increaseStock(Inventory inv)
    {
        Scanner scnr = new Scanner(System.in);
        System.out.println("Enter the name of food item you want to restock: ");
        String foodItem = scnr.nextLine();

        System.out.println("Enter the quantity to add: ");
        int addAmt = Integer.parseInt(scnr.nextLine());

        if(addAmt <=0 || addAmt>100)
        {
            System.out.println("Invalid value. Please ensure value is between 1 and 100");
            return;
        }
        inv.increaseStock(foodItem,addAmt);
    }

    @Override
    public void processOrder()
    {
        System.out.println("Manager is certainly processing an order...");
    }

    @Override
    public String toString()
    {
        return "Manager[Name= " + getUserName() + ", Admin Pin= " + adminPIN + "]";
    }

}
