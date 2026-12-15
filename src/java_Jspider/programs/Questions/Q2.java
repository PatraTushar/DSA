package java_Jspider.programs.Questions;

public class Q2 {

    static int prodOfElements(int[] arr) {

        int n = arr.length;

        int product = 1;

        for (int i = 0; i < n; i++) {

            product *= arr[i];
        }

        return product;
    }

    public static void main(String[] args) {

        int[] arr = {1, 3, 2, 4, 6};
        int prod = prodOfElements(arr);
        System.out.println(" Total Product = " + prod);


    }
}
