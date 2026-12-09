public class narrow {
    public static void main(String[] args) {
        double decimal = 99.75;
        int integer = (int) decimal;
        long largeNumber = 130;
        byte smallNumber = (byte) largeNumber;

        System.out.println("double to int: " + integer);
        System.out.println("long to byte: " + smallNumber);
    }
}
