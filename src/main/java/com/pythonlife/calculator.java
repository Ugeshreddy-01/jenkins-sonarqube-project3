package com.pythonlife.calculator;

import java.util.Scanner;

public class App {

    public static int add(int a, int b) {
        return a + b;
    }

    public static int subtract(int a, int b) {
        return a - b;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    public static double divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return (double) a / b;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("=================================");
        System.out.println(" PythonLife Calculator App ");
        System.out.println("=================================");

        System.out.print("Enter First Number: ");
        int num1 = scanner.nextInt();

        System.out.print("Enter Second Number: ");
        int num2 = scanner.nextInt();

        System.out.println("\nResults");
        System.out.println("Addition       : " + add(num1, num2));
        System.out.println("Subtraction    : " + subtract(num1, num2));
        System.out.println("Multiplication : " + multiply(num1, num2));

        try {
            System.out.println("Division       : " + divide(num1, num2));
        } catch (ArithmeticException e) {
            System.out.println("Division Error : " + e.getMessage());
        }

        scanner.close();
    }
}

