package com.Logical.operators;

import java.util.Scanner;

public class PositiveAndEven {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        // Both conditions must be true
        // formula of even number num % 2 == 0
        if (number > 0 && number % 2 == 0) {
            System.out.println(number + " is both positive and even.");
        } else {
            System.out.println(number + " is NOT both positive and even.");
        }

        sc.close();
    }
}