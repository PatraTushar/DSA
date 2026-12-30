package STRINGS.InterviewQuestions;

public class Q16 {

    static int largestVariance(String s) {

        // Time Complexity: O(26 × 26 × n) ≈ O(n)
        // Space Complexity: O(26) ≈ O(1)**


        int n = s.length();
        int result = 0;

        int[] freq = new int[26];

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            freq[ch - 'a']++;
        }

        for (char first = 'a'; first <= 'z'; first++) {

            for (char second = 'a'; second <= 'z'; second++) {

                if (first == second) continue;

                if (freq[first - 'a'] == 0 || freq[second - 'a'] == 0)
                    continue;

                int firstCount = 0;
                int secondCount = 0;

                int remainingSecond = freq[second - 'a'];

                for (int i = 0; i < n; i++) {

                    char ch = s.charAt(i);

                    if (ch == first) firstCount++;


                    else if (ch == second) {
                        secondCount++;
                        remainingSecond--;
                    }

                    if (secondCount > 0 && firstCount > secondCount) {
                        result = Math.max(result, firstCount - secondCount);
                    } else if (firstCount < secondCount && remainingSecond > 0) {
                        firstCount = 0;
                        secondCount = 0;
                    }
                }
            }
        }

        return result;
    }



    public static void main(String[] args) {

        //leeTCode->2272

        String s = "aababbb";
        System.out.println(largestVariance(s));


    }
}



// Intuition:
// 1. First, calculate the frequency of each character in the string.
// 2. Consider every possible pair of distinct characters because the maximum variance can be formed by any two characters.
// 3. Check both ordered pairs (a, b) and (b, a) because either character can have the higher frequency.
// 4. For each pair, traverse the string and maintain the frequency of both characters.
// 5. Calculate the difference only when both characters are present and firstCount is greater than secondCount.
// 6. Update the maximum variance whenever we find a larger positive difference.
// 7. If secondCount becomes greater than firstCount, reset both counts if another occurrence of the second character is available.
// 8. Use remainingSecond to check whether another occurrence of the second character is available before resetting.
// 9. Finally, return the maximum variance found across all pairs.