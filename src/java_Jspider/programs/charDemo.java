package java_Jspider.programs;

import java.util.Scanner;

public class charDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print(" Enter the size of the array that you want to create :- ");

        int size = sc.nextInt();

        char[] vowels = new char[size];

        for (int i = 0; i < size; i++) {

            System.out.println(" Enter the " + (i + 1) + " character ");
            vowels[i] = sc.next().charAt(0);
        }


        for (int i = 0; i < size; i++) {

            System.out.print(vowels[i] + " ");
        }




    }
}
