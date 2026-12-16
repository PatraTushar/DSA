package java_Jspider.programs.Questions;

public class Q14 {

    static int productInOddPosition(int[] arr) {

        int n = arr.length;
        int product = 1;

        for (int i = 0; i < n; i++) {

            if (i % 2 == 0) product *= arr[i];


        }

        return product;
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};
        System.out.println(productInOddPosition(arr));
    }
}
