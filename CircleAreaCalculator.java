package com.example;

import java.util.Scanner;

public class CircleAreaCalculator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("bán kính : ");
        double r = sc.nextDouble();
        double A = Math.PI * r * r;
        System.out.print("Diện tích : ");
        System.out.printf("%.2f", A);
        sc.close();
    }
    
}
