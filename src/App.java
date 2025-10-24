
public class App {

    public static void tableof(int number) {
        System.out.println("Multiplication Table of " + number + ":");

        // Loop from 1 to 10 (inclusive)
        for (int i = 1; i <= 10; i++) {
            // Calculate the product
            int product = number * i;
            // Print the result in a formatted way
            System.out.println(number + " x " + i + " = " + product);
        }
    }

    public static void main(String[] args) {
        tableof(2);
        tableof(3);
        tableof(4);
    }
}
