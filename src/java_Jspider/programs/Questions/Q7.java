package java_Jspider.programs.Questions;

public class Q7 {

    static boolean isPrime(int num) {

        if (num <= 1) return false;

        for (int i = 2; i * i <= num; i++) {

            if (num % i == 0) return false;
        }

        return true;
    }


    static int sumOfPrime(int[] arr) {

        int n = arr.length;
        int sum = 0;

        for (int i = 0; i < n; i++) {

            if (isPrime(arr[i])) sum += arr[i];
        }

        return sum;
    }

    public static void main(String[] args) {

        int[] arr = {1, 4, 8, 10, 5};
        System.out.println(sumOfPrime(arr));

    }
}
