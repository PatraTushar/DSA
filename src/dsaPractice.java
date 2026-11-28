import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;

public class dsaPractice {


    static int longestConsecutiveSubsequence(int[] nums) {


        HashSet<Integer> set = new HashSet<>();
        int longest = 0;

        for (int ele : nums) {

            set.add(ele);

        }

       for (int ele:set){

           if (!set.contains(ele-1)){

               int curr=ele;
               int length=0;

               while (set.contains(curr)){

                   length++;
                   curr++;
               }

               longest=Math.max(longest,length);
           }
       }

        return longest;
    }


    public static void main(String[] args) {

        int[] arr = {102, 4, 100, 1, 101, 3, 2, 1, 1};
        System.out.println(longestConsecutiveSubsequence(arr));


    }

}


