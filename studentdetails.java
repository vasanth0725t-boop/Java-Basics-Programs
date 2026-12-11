import java.util.Scanner;

public class studentdetails {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Age: ");
        int age = sc.nextInt();
        
        System.out.print("Marks: ");
        double marks = sc.nextDouble();

        System.out.println(name);
        System.out.println(age);
        System.out.println(marks);

        sc.close();
    }
}
