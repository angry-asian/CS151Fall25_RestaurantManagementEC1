package Users;

import OrderSystem.Order;
import StorageUnits.Database;
import StorageUnits.Inventory;

import java.util.Map;
import java.util.Scanner;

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
        return inputPIN == adminPIN;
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
    
    public void processOrder(Order order, Inventory inv, Database db) {
        Scanner scnr = new Scanner(System.in);
        boolean exit = false;

        while (!exit) {
            System.out.println("\n--- Manager Menu ---");
            System.out.println("1. View all orders");
            System.out.println("2. Update item price");
            System.out.println("3. View revenue");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = scnr.nextInt();
            scnr.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("\n--- Orders ---");
                    if (db.getAllOrders().isEmpty()) {
                        System.out.println("No orders available.");
                    } else {
                        for (Map.Entry<String, Order> entry : db.getAllOrders().entrySet()) {
                            System.out.println(entry.getKey() + ": " + entry.getValue());
                        }
                    }
                    break;

                case 2:
                    System.out.print("Enter item name: ");
                    String item = scnr.nextLine();
                    System.out.print("Enter new price: ");
                    double price = scnr.nextDouble();
                    scnr.nextLine();

                    try {
                        db.updateItemPrice(item, price);
                        System.out.println("Price updated for " + item + " to $" + price);
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 3:
                    System.out.println("Total revenue: $" + db.getTotalRevenue());
                    break;

                case 4:
                    exit = true;
                    System.out.println("Exiting Manager Menu...");
                    break;

                default:
                    System.out.println("Invalid choice, try again.");
            }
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
