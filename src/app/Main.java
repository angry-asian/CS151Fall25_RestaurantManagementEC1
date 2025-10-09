package app;

import java.util.Scanner;


public class Main {
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        boolean bomboclat = true;
        while(bomboclat) {
            System.out.println("1. Run App, 2. Run Unit Test, or type 'exit' to quit program.");
            System.out.print("Select: ");
            String choice = sc.nextLine().trim().toLowerCase();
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
            if(choice.equals("exit")) {
                System.out.println();
                System.out.println("Goodbye.");
                System.out.println();
                break;
            }
            System.out.println("Invalid choice. Please enter 1, 2, or exit.");
        }
        sc.close();
    }
}
