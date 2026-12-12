package java_Jspider.programs.Questions;

import java.util.Arrays;
import java.util.Scanner;

public class Program1 {

    static void isEven(int[] arr) {

        int size = arr.length;

        System.out.println(" Even elements are ");
        for (int i = 0; i < size; i++) {

            int ele = arr[i];
            if (ele % 2 == 0) {

                System.out.println(ele);
            }
        }

    }

    static void isOdd(int[] arr) {

        int size = arr.length;

        System.out.println(" Odd elements are ");
        for (int i = 0; i < size; i++) {

            int ele = arr[i];
            if (ele % 2 != 0) {

                System.out.println(ele);
            }
        }

    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println(" Enter the size of the array you want to create :- ");
        int size = sc.nextInt();

        int[] number = new int[size];

        for (int i = 0; i < size; i++) {

            System.out.println(" Enter the " + (i + 1) + " element ");
            number[i] = sc.nextInt();

        }


        System.out.println(Arrays.toString(number));

        isEven(number);
        isOdd(number);


    }
}
