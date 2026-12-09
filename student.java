import java.util.Scanner;

public class student {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Number of students: ");
        int count = input.nextInt();
        if (count <= 0) {
            System.out.println("Enter at least one student.");
            input.close();
            return;
        }

        int total = 0;

        for (int i = 1; i <= count; i++) {
            System.out.print("Marks for student " + i + ": ");
            total += input.nextInt();
        }

        System.out.println("Average: " + (double) total / count);
    }
}
