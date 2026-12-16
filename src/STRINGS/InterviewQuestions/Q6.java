package STRINGS.InterviewQuestions;

import java.util.Arrays;

public class Q6 {

    // Time Complexity:   k == 1 → O(n²)    k > 1 → O(n log n)
    // Space Complexity: O(n)

    static String orderlyQueue(String s, int k) {

        String result = s;

        if (k == 1) {



            for (int i = 1; i < s.length(); i++) {

                String rotated = s.substring(i) + s.substring(0, i);

                if (rotated.compareTo(result) < 0) {

                    result=rotated;
                }

            }


        } else {

            char[] chars = s.toCharArray();;
            Arrays.sort(chars);
            return new String(chars);
        }

        return result;


    }

    public static void main(String[] args) {

        // leeTCode->899

        String s = "baaca";
        int k = 3;
        String ans = orderlyQueue(s, k);
        System.out.println(ans);
    }
}


// Case 1: When k = 1
//1. Initialize a variable result with the original string s.
//2. Run a loop from index 1 to s.length() - 1.
//3. In each iteration, divide the string into two parts:
//   - First part: s.substring(i)
//   - Second part: s.substring(0, i)
//4. Concatenate both parts to
// kgenerate a rotated string.
//5. Compare the rotated string with result using compareTo().
//6. If the rotated string is lexicographically smaller, update result.
//7. After checking all possible rotations, return result.


// Case 2: When k > 1
//1. Convert the given string into a character array using toCharArray().
//2. Sort the character array using Arrays.sort().
//3. Convert the sorted character array back into a string using new String(chars).
//4. Return the sorted string.



// Intuition
//Case 1: When k = 1
//
//When k = 1, we can only select the first character and move it to the end of the string.
//
//For example, "baaca":
//- We can move b to the end → "aacab".
//- Again, we can move the first character to the end → "acaba".
//- We continue this process.
//So, we can only generate different rotations of the original string, not arbitrary arrangements.
//Therefore, we check all possible rotations and return the lexicographically smallest one.
//Case 2: When k > 1
//When k is greater than 1, we can select multiple characters and move them to the end.
//This gives us enough flexi9bility to rearrange the string into any possible order.
//Therefore, the lexicographically smallest arrangement is obtained by sorting the characters in ascending order.
//
//In short:
//- k == 1 → Only rotations are possible → Check all rotations.
//- k > 1 → Any permutation is possible → Sort the characters.