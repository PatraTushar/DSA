package java_Jspider.programs.Questions;

public class Q5 {

    static int productOfEven(int[] arr) {

        int n = arr.length;
        int product = 1;

        for (int i = 0; i < n; i++) {

            if (arr[i] % 2 == 0) product *= arr[i];
        }

        return product;


    }

    public static void main(String[] args) {

        int[] arr = {1, 3, 2, 6, 7};
        System.out.println(" Product Of Even Elements " + productOfEven(arr));
    }
}
