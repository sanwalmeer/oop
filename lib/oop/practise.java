package lib.oop;

import java.util.Scanner;

public class practise {
    public static void main(String[] args) {
        System.out.println("Enter the array size");
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] array = new int[size];
        for (int i = 0; i < array.length; i++) {
            System.out.println("Enter number");
            array[i] = sc.nextInt();
        }
        for (int i = 0; i < array.length; i++) {
            System.out.println("These are Array Number " + array[i]);
        }
        int max = array[0];
        int min = array[0];
        for (int i = 0; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }
            if (array[i] < min) {
                min = array[i];
            }
        }

        System.out.println("Maximum Number is this" + max);
        System.out.println("Minimum Number is this" + min);

    }

}
