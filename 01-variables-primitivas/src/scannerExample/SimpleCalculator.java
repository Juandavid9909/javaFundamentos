package scannerExample;

import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int firstNumber = getNumber(scanner, "Ingrese el primer número");
        int secondNumber = getNumber(scanner, "Ingrese el segundo número");

        printArithmeticOperations(firstNumber, secondNumber);
        compareNumber(firstNumber, secondNumber);

        scanner.close();
    }

    public static int getNumber(Scanner scanner, String message) {
        System.out.println(message);
        int number = scanner.nextInt();

        return number;
    }

    public static void printArithmeticOperations(int firstNumber, int secondNumber) {
        System.out.println("La suma de a + b = " + (firstNumber + secondNumber));
        System.out.println("La diferencia de a - b = " + (firstNumber - secondNumber));
    }

    public static void compareNumber(int firstNumber, int secondNumber) {
        if(firstNumber > secondNumber) {
            System.out.println("El primer número es mayor");
        }
        else {
            System.out.println("El segundo número es mayor o igual");
        }
    }
}
