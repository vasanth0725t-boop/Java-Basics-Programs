public class swap {
    public static void main(String[] args) {
        int first = 10;
        int second = 20;

        System.out.println("Before swap: first = " + first + ", second = " + second);

        int temp = first;
        first = second;
        second = temp;

        System.out.println("After swap: first = " + first + ", second = " + second);
    }
}