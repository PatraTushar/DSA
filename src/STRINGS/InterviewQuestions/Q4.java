package STRINGS.InterviewQuestions;

public class Q4 {


    static String intToRomansI(int num) {


        // Time Complexity: O(1)
        // Space Complexity: O(1)


        int[] values = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        String[] symbols = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};

        int i = 0;
        StringBuilder res = new StringBuilder();


        while (num > 0) {


            if (i < values.length && num >= values[i]) {

                while (num >= values[i]) {

                    res.append(symbols[i]);
                    num -= values[i];
                }

                i++;


            } else {

                while (num < values[i]) {

                    i++;
                }

            }

        }


        return res.toString();

    }


    static String intToRoman(int num) {

        // Time Complexity: O(1)
        // Space Complexity: O(1)


        int[] values = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        String[] symbols = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};

        StringBuilder sb = new StringBuilder();


        for (int i = 0; i < values.length; i++) {

            while (num >= values[i]) {

                num -= values[i];
                sb.append(symbols[i]);

            }
        }

        return sb.toString();


    }


    public static void main(String[] args) {

        // leeTCode->12

        int num = 3749;
        System.out.println(intToRoman(num));
    }
}
