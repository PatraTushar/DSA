package java_Jspider.programs.Questions;

public class Q3 {

    static int sumOfEvenEle(int[] arr) {

        int n = arr.length;

        int evenSum = 0;

        for (int i = 0; i < n; i++) {

            if (arr[i] % 2 == 0) evenSum += arr[i];
        }

        return evenSum;
    }

    public static void main(String[] args) {

        int[] arr = {1, 4, 3, 2, 6, 5};
        int sum = sumOfEvenEle(arr);
        System.out.println(" Sum of Even Elements " + sum);


    }
}
