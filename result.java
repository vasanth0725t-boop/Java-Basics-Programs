
import java.util.Scanner;

public class result {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter marks: ");
        double marks = sc.nextDouble();
        String result = marks >= 35 ? "Pass" : "Fail";
        System.out.println(result);

        sc.close();
    }
}
