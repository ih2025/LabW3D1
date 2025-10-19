package com.ironhack.calculator;

import java.util.Scanner;

public class CalculatorSwitch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char option;

        do {
            System.out.print("Enter operation (+, -, *, /) or 's' to exit: ");
            option = sc.next().charAt(0);
            sc.nextLine();

            if (option == 's') {
                System.out.println("Exiting calculator...");
                break;
            }

            System.out.print("Enter first number: ");
            double num1 = sc.nextDouble();
            sc.nextLine();

            System.out.print("Enter second number: ");
            double num2 = sc.nextDouble();
            sc.nextLine();

            double result;
            switch (option) {
                case '+':
                    result = add(num1, num2);
                    System.out.println("Result: " + result);
                    break;
                case '-':
                    result = substract(num1, num2);
                    System.out.println("Result: " + result);
                    break;
                case '*':
                    result = multiply(num1, num2);
                    System.out.println("Result: " + result);
                    break;
                case '/':
                    result = divide(num1, num2);
                    System.out.println("Result: " + result);
                    break;
                default:
                    System.out.println("Invalid operation!");
                    break;
            }

        } while (true);
    }

    private static double add(double a, double b) {
        return a + b;
    }

    private static double substract(double a, double b) {
        return a - b;
    }

    private static double multiply(double a, double b) {
        return a * b;
    }

    private static double divide(double a, double b) {
        return a / b;
    }
}

