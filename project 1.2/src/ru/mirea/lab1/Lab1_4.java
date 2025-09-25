package ru.mirea.lab1;

import java.util.Scanner;

public class Lab1_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

            System.out.println("Введите кол-во элементов для массива");

        int length = sc.nextInt();
        int[] array = new int[length];

            System.out.println("Введите элементы масства построчно");

            for (int i = 0; i < length; i++) {
            array[i] = sc.nextInt();
        }
        // 3. while
        int Wsum = 0;
        int i = 0;
            while (i < length) {
            Wsum += array[i];
            i++;
        }

        //do while
        int DWsum= 0;
        int j = 0;
            do {
            DWsum += array[j];
            j++;
        } while (j < length);

        // min max
        int max = 0;
        int min = 0;
            for (int k = 1; k < length; k++) {
            if (array[k] > max) {
                max = array[k];
            }
            if (array[k] < min) {
                min = array[k];
            }
        }

        // 6. Вывод результатов
            System.out.println("Сумма элементов (while): " + Wsum);
            System.out.println("Сумма элементов (do while): " + DWsum);
            System.out.println("Максимальный элемент: " + max);
            System.out.println("Минимальный элемент: " + min);




    }

}
