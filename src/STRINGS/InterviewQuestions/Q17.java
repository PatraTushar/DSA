package STRINGS.InterviewQuestions;

public class Q17 {

    static boolean repeatedSubstringPattern(String s) {

        // Time Complexity:  O(n²)
        // Space Complexity: O(n)

        int length = s.length();

        for (int i = length / 2; i >= 1; i--) {

            if (length % i == 0) {

                int times = length / i;
                String pattern = s.substring(0, i);
                String newString = "";

                while (times > 0) {

                    newString += pattern;
                    times--;

                }

                if (newString.equals(s)) return true;


            }


        }

        return false;


    }


    static boolean repeatedSubstringPatternI(String s) {

        // Time Complexity:  O(n)
        // Space Complexity: O(1)

        int n = s.length();
        int count = 0;

        for (int i = 1; i < n; i++) {

            char ch = s.charAt(i);

            if (ch == s.charAt(0)) {
                count = i;

                if (n % count == 0) break;

                count = 0;
            }
        }

        if (count == 0) return false;

        for (int i = 0; i < n; i++) {

            if (s.charAt(i) != s.charAt(i % count)) return false;
        }

        return true;

    }


    public static void main(String[] args) {

        // leeTCode->459

        String s = "abcabcabcabc";
        System.out.println(repeatedSubstringPattern(s));
        System.out.println(repeatedSubstringPatternI(s));


    }
}
