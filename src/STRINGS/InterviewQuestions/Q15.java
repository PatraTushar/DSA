package STRINGS.InterviewQuestions;

public class Q15 {

    static boolean checkFreq(String s) {
        int n = s.length();
        int[] freq = new int[26];

        for (int i = 0; i < n; i++) {

            char ch = s.charAt(i);
            freq[ch - 'a']++;

            if (freq[ch - 'a'] >= 2) return true;
        }

        return false;


    }


    static boolean canSwap(String s, String goal) {

        int length = s.length();
        int numberOfSwaps = 0;
        int firstIndex = -1;
        int secondIndex = -1;

        for (int i = 0; i < length; i++) {

            if (s.charAt(i) != goal.charAt(i)) {

                numberOfSwaps++;

                if (numberOfSwaps == 1) firstIndex = i;

                else if (numberOfSwaps == 2) secondIndex = i;

            }
        }

        return numberOfSwaps == 2 && s.charAt(firstIndex) == goal.charAt(secondIndex) && s.charAt(secondIndex) == goal.charAt(firstIndex);
    }

    public static boolean buddyStrings(String s, String goal) {

        // Time Complexity: O(n)
        // Space Complexity: O(1)

        int m = s.length();
        int n = goal.length();

        if (m != n) return false;

        if (s.equals(goal)) {

            if (checkFreq(s)) return true;

        } else {

            return canSwap(s, goal);


        }


        return false;


    }


    public static void main(String[] args) {

        //leeTCode->859

        String s = "ab";
        String goal = "ba";
        System.out.println(buddyStrings(s, goal));
    }
}


// INTUITION:
//
// We need to check whether we can make string s equal to goal
// by swapping exactly two characters in s.
//
// There are two possible cases:
//
// CASE 1: If both strings are already equal:
//
// We need at least one duplicate character.
// Because swapping two identical characters will keep
// the string unchanged.
//
// So, we use checkFreq() to check whether any character
// appears at least twice.
//
// CASE 2: If both strings are different:
//
// We find the positions where characters in s and goal differ.
//
// If exactly two positions are different:
// Store those two indexes.
//
// Now check whether swapping the characters at those
// two positions in s makes it equal to goal.
//
// If yes, return true; otherwise, return false.
//
// If the number of different positions is not exactly two,
// return false.