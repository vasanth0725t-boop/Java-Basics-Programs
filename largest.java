import java.util.Scanner;

public class largest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter two numbers: ");
        int first = sc.nextInt();
        int second = sc.nextInt();

        if (first > second) {
            System.out.println("Largest number: " + first);
        } else if (second > first) {
            System.out.println("Largest number: " + second);
        } else {
            System.out.println("Both numbers are equal: " + first);
        }

        sc.close();
    }
}
