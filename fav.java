import java.util.Scanner;

public class fav {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your favorite color: ");
        String color = sc.nextLine();

        System.out.print("Enter your favorite food: ");
        String food = sc.nextLine();

        System.out.println("Your favorite color is: " + color);
        System.out.println("Your favorite food is: " + food);

        sc.close();
    }

}
