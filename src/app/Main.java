package app;

import java.util.Scanner;
import StorageUnits.Database;
import StorageUnits.Inventory;


public class Main {
    Inventory inv = new Inventory();
    Database db = new Database();
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        boolean bomboclat = true;
        while(bomboclat) {
            System.out.println("1. Run App, 2. Run Unit Test, or type 'EXIT' to quit program.");
            System.out.print("Select: ");
            String choice = sc.nextLine().trim();
            if(choice.equals("1")) {
                System.out.println();
                System.out.println("Starting application UI");
                System.out.println();
                UI.runUI();
                break;
            }
            if(choice.equals("2")) {
                System.out.println();
                System.out.println("Running unit tests...");
                System.out.println();
                UnitTest.runTests();
                break;
            }
            if(choice.equals("EXIT")) {
                System.out.println();
                System.out.println("Goodbye.");
                System.out.println();
                break;
            }
            System.out.println("Invalid choice. Please enter 1, 2, or EXIT.");
        }
        sc.close();
    }
}
