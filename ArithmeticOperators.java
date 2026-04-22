package com.example;

import java.util.Scanner;

public class ArithmeticOperators {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập số thứ nhất (firstNumber): ");
        int firstNumber = sc.nextInt();
        System.out.print("Nhập số thứ hai (secondNumber): ");
        int secondNumber = sc.nextInt();
        System.out.print(" ");

        int sum = firstNumber + secondNumber;
        int difference = firstNumber - secondNumber;
        int product = firstNumber * secondNumber;
        double quotient = (double) firstNumber / secondNumber;
        int remainder = firstNumber % secondNumber;

        System.out.println("--- Kết quả ---");
        System.out.println("firstNumber = " + firstNumber);
        System.out.println("secondNumber = " + secondNumber);
        System.out.println("Tổng = " + sum);
        System.out.println("Hiệu = " + difference);
        System.out.println("Tích = " + product);
        System.out.println("Thương = " + (int)quotient);
        System.out.println("Phần dư = " + remainder);

        sc.close();
    }
}
