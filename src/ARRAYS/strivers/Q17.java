package ARRAYS.strivers;


import java.util.HashSet;

public class Q17 {

    static int longestConsecutiveSubsequenceI(int[] nums) {

        // Time Complexity: O(n^2)
        // Space Complexity: O(n)

        int n = nums.length;
        HashSet<Integer> set=new HashSet<>();
        int longest=0;

        for (int ele:nums){

            set.add(ele);

        }

        for (int i = 0; i < n; i++) {

            int curr=nums[i];
            int length=0;

            while (set.contains(curr)){

                length++;
                curr++;
            }

            longest=Math.max(length,longest);


        }

        return longest;
    }


    static int longestConsecutiveSubsequence(int[] arr) {

        // Time Complexity: O(n)
        // Space Complexity: O(n)

        HashSet<Integer> set = new HashSet<>();
        int longest = 0;

        for (int ele : arr) {

            set.add(ele);
        }


        for (int ele : set) {

            if (!set.contains(ele-1)){

                int curr=ele;
                int count=1;

                while (set.contains(curr+1)){

                    count++;
                    curr++;
                }

                longest=Math.max(count,longest);


            }

        }

        return longest;

    }

    public static void main(String[] args) {

        // Longest consecutive subsequence (leeTCode->128)


        int[] arr = {102, 4, 100, 1, 101, 3, 2, 1, 1};
        System.out.println(longestConsecutiveSubsequence(arr));

        int[] num={0,3,7,2,5,8,4,6,0,1};
        System.out.println(longestConsecutiveSubsequence(num));


    }
}


// Logic

// Try implementing it yourself using these steps:
//1. Create a HashSet and insert all array elements into it.
//2. Traverse the HashSet.
//3. For each element, check whether its previous element (ele - 1) exists in the HashSet.
//4. If it exists, skip that element because it is not the starting point of a sequence.
//5. If it doesn't exist, consider the current element as the starting point.
//6. Check whether consecutive elements (ele + 1, ele + 2, etc.) exist in the HashSet.
//7. Count the consecutive elements.
//8. Update the maximum length.
//9. Return the maximum length.
