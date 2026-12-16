package java_Jspider.programs.Questions;

public class Q11 {

    static int sumOfEvenIndices(int[] arr) {

        int n = arr.length;
        int sum = 0;

        for (int i = 0; i < n; i++) {

            if (i % 2 == 0) sum += arr[i];
        }

        return sum;

    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};
        System.out.println(sumOfEvenIndices(arr));

    }
}
