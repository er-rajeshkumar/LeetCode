
class Solution {

    public static int countDigit(int num) {
        int n = num;
        int d = 0;

        while (n > 0) {
            d++;
            n = n / 10;
        }

        return d;
    }

    public int compress(char[] chars) {

        int result = 0;
        int i = 0;

        while (i < chars.length) {

            char curr = chars[i];
            int count = 0;

            // Count consecutive characters
            while (i < chars.length && curr == chars[i]) {
                count++;
                i++;
            }

            // Write the character
            chars[result++] = curr;

            // Write count if greater than 1
            if (count > 1) {

                String num = String.valueOf(count);

                for (int j = 0; j < num.length(); j++) {
                    chars[result++] = num.charAt(j);
                }
            }
        }

        return result;
    }
}
