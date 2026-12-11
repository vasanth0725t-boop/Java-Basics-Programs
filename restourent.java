import java.util.Scanner;

public class restourent {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int choice;
        do {
            System.out.println("Welcome to the Restaurant!");
            System.out.println("1. Order Food");
            System.out.println("2. View Menu");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

        } while (choice != 0);
        System.out.println("Program exited!");
        sc.close();
    }
}
