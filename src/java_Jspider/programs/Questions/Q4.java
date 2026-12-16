package java_Jspider.programs.Questions;

public class Q4 {

    static int sumOfOdd(int[] arr) {

        int n = arr.length;

        int sum = 0;
        for (int i = 0; i < n; i++) {

            if (arr[i] % 2 != 0) sum += arr[i];

        }

        return sum;
    }

    public static void main(String[] args) {

        int[] arr = {12, 19, 21, 45, 10};
        System.out.println(" Sum Of Odd Elements Are :- " + sumOfOdd(arr));
    }
}
