package ru.mirea.lab1;
import java.util.Scanner;

import java.util.Scanner;

public class Lab1_6 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Введите число");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Введите положительное число");
        } else if (n == 0) {
            System.out.println("!0 = 1");
        } else {
            int res = 1;
            for (int i = 1; i <= n; i++) {
                res = res * i;
            }
            System.out.println("Факториал числа " + n + " = " + res);
        }

    }
}



