package ru.mirea.lab1;
import java.util.Scanner;

public class Lab1_5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Введите аргументы через пробел");
        String line = sc.nextLine();

        String[] array = line.split(" ");

        System.out.println("\nИтоговые аргументы");

        for (int i = 0; i < array.length; i++) {
            System.out.println("Аргумент " + i + " = " + array[i]);
        }

    }
}
