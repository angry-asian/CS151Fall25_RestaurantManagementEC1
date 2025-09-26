import java.util.Scanner;

public abstract class User {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean running = true;
        String msg = " ";

        while (running) {
            System.out.println("=== Restaurant Management ===");
            System.out.println("Please select what type of user you are:");
            System.out.println("1) Customer");
            System.out.println("2) Employee");
            System.out.println("q) Quit");
            System.out.println();
            System.out.println(msg);
            System.out.print("\nSelect an option: ");

            String input = sc.nextLine(); 


            System.out.println();
            running = false;
        }

        System.out.println("\nGoodbye!");
        sc.close(); 
    }
}
