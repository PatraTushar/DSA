
class Test {

    class Solution {
        public int largestVariance(String s) {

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
    }

    public static void main(String[] args) {


    }

}
