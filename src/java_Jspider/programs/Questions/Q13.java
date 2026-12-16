package java_Jspider.programs.Questions;

public class Q13 {

    static int sumInEvenPosition(int[] arr) {

        int n = arr.length;

        int sum = 0;

        for (int i = 0; i < n; i++) {

            if (i % 2 != 0) sum += arr[i];
        }

        return sum;
    }

    public static void main(String[] args) {

        int[] arr = {2, 4, 6, 8, 10};
        System.out.println(sumInEvenPosition(arr));
    }
}
