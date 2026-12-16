package java_Jspider.programs.Questions;

public class Q8 {

    static boolean isPrime(int num) {

        if (num <= 1) return false;

        for (int i = 2; i * i <= num; i++) {

            if (num % i == 0) return false;
        }

        return true;
    }

    static int productOfPrime(int[] arr) {

        int n = arr.length;
        int product = 1;

        for (int i = 0; i < n; i++) {

            if (isPrime(arr[i])) product *= arr[i];

        }


        return product;
    }

    public static void main(String[] args) {

        int[] arr = {1, 3, 8, 10, 7};
        System.out.println(productOfPrime(arr));
    }
}
