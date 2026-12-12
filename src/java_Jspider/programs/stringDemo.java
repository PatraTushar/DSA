package java_Jspider.programs;

import java.util.Arrays;
import java.util.Scanner;

public class stringDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print(" Enter the size of the array you want to create : ");

        int size = sc.nextInt();

        String[] names = new String[size];


        for (int i = 0; i < size; i++) {

            System.out.println(" Enter the " + (i + 1) + " name ");
            names[i] = sc.next();
        }


        for (int i = 0; i < size; i++) {

            System.out.print(names[i] + " ");
        }


        //  System.out.println(Arrays.toString(names));
    }
}
