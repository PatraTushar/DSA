package STRINGS.InterviewQuestions;

public class Q1 {


    static int compress(char[] chars) {

        // Time Complexity: O(n)
        // Space Complexity: O(1)

        int length = chars.length;
        int index = 0;
        int i = 0;

        if (length == 1) return length;


        while (i < length) {

            char currChar = chars[i];
            int count = 0;

            while (i < length && currChar == chars[i]) {
                i++;
                count++;
            }

            chars[index++] = currChar;

            if (count > 1) {

                String countString = Integer.toString(count);

                for (int j = 0; j < countString.length(); j++) {

                    chars[index++] = countString.charAt(j);
                }

            }


        }

        return index;

    }


    public static void main(String[] args) {

        // leeTCode->443

        char[] chars = {'a', 'a', 'b', 'b', 'c', 'c', 'c'};
        System.out.println(compress(chars));

    }
}


/*
 * INTUITION:
 *
 * 1. Use two pointers:
 *    - i: Reads the characters and counts consecutive occurrences.
 *    - index: Writes the compressed characters into the same array.
 *
 * 2. Traverse the array and identify groups of consecutive
 *    identical characters.
 *
 * 3. For each group:
 *    - Store the character at chars[index].
 *    - If its count is greater than 1, convert the count into
 *      a String and store each digit in the array.
 *
 * 4. Continue until all characters are processed.
 *
 * 5. Return index, which represents the length of the
 *    compressed array.
 *
 * NOTE:
 * We use the same input array for reading and writing,
 * so no extra array is required.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1) auxiliary space
 */

