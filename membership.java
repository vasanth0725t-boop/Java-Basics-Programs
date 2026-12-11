public class membership {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter units: ");
        int units = sc.nextInt();

        double bill;

        if (units < 0) {
            System.out.println("No charge");
        } 

        sc.close();
    }
}