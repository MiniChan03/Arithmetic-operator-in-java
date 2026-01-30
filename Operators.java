import java.util.Scanner;

public class Operators {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first value:");
        int first = sc.nextInt();

        System.out.println("Enter second value:");
        int second = sc.nextInt();

        int sum = first + second;
        int subtract = first - second;
        int multiply = first * second;
        int division = first / second;
        int remainder = first % second;

        System.out.println("Sum is: " + sum);
        System.out.println("Subtraction is: " + subtract);
        System.out.println("Multiplication is: " + multiply);
        System.out.println("Division is: " + division);
        System.out.println("Remainder is: " + remainder);
    }
}
