package STRINGS.InterviewQuestions;

public class Q16 {

    static int largestVariance(String s) {

        // Time Complexity: O(26 × 26 × n) ≈ O(n)
        // Space Complexity: O(26) ≈ O(1)**


        int[] freq = new int[26];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        int result = 0;

        for (char first = 'a'; first <= 'z'; first++) {

            for (char second = 'a'; second <= 'z'; second++) {

                if (freq[first - 'a'] == 0 || freq[second - 'a'] == 0) continue;

                int firstCount = 0;
                int secondCount = 0;

                boolean pastSecond = false;

                for (char ch : s.toCharArray()) {

                    if (ch == first) firstCount++;

                    if (ch == second) secondCount++;

                    if (secondCount > 0) result = Math.max(result, firstCount - secondCount);

                    else {

                        if (pastSecond) {

                            result = Math.max(result, firstCount - 1);
                        }
                    }

                    if (secondCount > firstCount) {
                        secondCount = 0;
                        firstCount = 0;

                        pastSecond = true;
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


// INTUITION:
//
// For every pair of two different characters (first, second),
// we try to find a substring where:
//
// 1. Both characters appear at least once.
// 2. The frequency of first character should be maximum.
// 3. The frequency of second character should be minimum.
//
// Variance = firstCount - secondCount
//
// We use two variables:
// firstCount  -> Counts occurrences of the first character.
// secondCount -> Counts occurrences of the second character.
//
// We traverse the string and update these two counts.
//
// If secondCount > firstCount:
// It means the current difference becomes negative.
// So, we reset both counters to 0 and start looking for
// a better substring.
//
// We also maintain a boolean variable pastSecond:
// It helps us handle the case where we reset the counters
// but still need to consider a substring containing
// at least one occurrence of the second character.
//
// Whenever both characters are present, we calculate
// firstCount - secondCount and update the maximum variance.
//
// We repeat this process for every possible pair of
// different characters and return the maximum variance.