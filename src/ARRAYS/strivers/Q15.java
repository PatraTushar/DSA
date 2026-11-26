package ARRAYS.strivers;

import java.util.Arrays;

public class Q15 {

    static void swap(int[] arr, int a, int b) {

        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }


    static void reverse(int[] arr, int left, int right) {

        while (left < right) {

            swap(arr, left, right);
            left++;
            right--;
        }
    }


    static int findFirstGreatestElementOfBreakingPoint(int[] arr, int target) {

        int n = arr.length;
        int greaterIndex = -1;

        for (int i = n - 1; i >= 0; i--) {

            if (arr[i] > target) {

                greaterIndex = i;
                break;

            }

        }

        return greaterIndex;
    }


    static void nextPermutation(int[] nums) {

        // Time Complexity (TC): O(n)
        //Space Complexity (SC): O(1)

        int n = nums.length;

        int breakingPoint = -1;

        for (int i = n - 2; i >= 0; i--) {

            if (nums[i] < nums[i + 1]) {

                breakingPoint = i;
                break;
            }

        }


        if (breakingPoint != -1) {

            int greatest =findFirstGreatestElementOfBreakingPoint(nums,nums[breakingPoint]);

            swap(nums,breakingPoint,greatest);
            reverse(nums,breakingPoint+1,n-1);


        } else {

            reverse(nums,0,n-1);


        }





    }


    public static void main(String[] args) {

        int[] arr = {1, 3, 2};
        nextPermutation(arr);
        System.out.println(Arrays.toString(arr));
    }
}
