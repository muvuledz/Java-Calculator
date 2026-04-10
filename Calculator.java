import java.util.Scanner;

public class Calculator{
   
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args){
        while (true) { 
            System.out.println("Enter first Number:");
            int firstNumber = input.nextInt();

            System.out.println("Enter second Number:");
            int secondNumber = input.nextInt();

            System.out.println("Choose an operation: ");
            System.out.println("1. Add \n 2. Subtract \n 3. Multiply \n 4. Divide");
            int choice = input.nextInt();

            if(choice == 1){
                System.out.println("Result: " + add(firstNumber, secondNumber));
            } else if (choice == 2) {
                System.out.println("Result: " + subtract(firstNumber, secondNumber));
            } else if (choice == 3) {
                System.out.println("Result: " + multiply(firstNumber, secondNumber));
            } else if (choice == 4) {
                System.out.println("Result: " + divide(firstNumber, secondNumber));
            } else {
                System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    public static int add(int a, int b){
        return a + b;
    }

    public static int subtract(int a, int b){
        return a - b;
    }
    public static int multiply(int a, int b){
        return a * b;
    }
    public static int divide(int a, int b){
        if (b == 0) {
            System.out.println("Error: Division by zero is not allowed.");
            return 0; // Return 0 or you could throw an exception
        }
        return a / b;
    }

}