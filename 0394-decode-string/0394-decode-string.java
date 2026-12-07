
class Solution {

    public static boolean isDigit(char ch) {
        return ch >= '0' && ch <= '9';
    }

    public String decodeString(String s) {

        StringBuilder result = new StringBuilder();
        Deque<Character> stack = new ArrayDeque<>();

        for (char ch : s.toCharArray()) {

            if (ch != ']') {
                stack.push(ch);
            } 
            else {
                // Extract string inside brackets
                StringBuilder temp = new StringBuilder();

                while (stack.peek() != '[') {
                    temp.insert(0, stack.pop());
                }

                stack.pop(); // Remove '['

                // Extract complete number
                StringBuilder number = new StringBuilder();

                while (!stack.isEmpty() && isDigit(stack.peek())) {
                    number.insert(0, stack.pop());
                }

                int count = Integer.parseInt(number.toString());

                // Repeat the extracted string
                StringBuilder repeated = new StringBuilder();

                for (int i = 0; i < count; i++) {
                    repeated.append(temp);
                }

                // Push decoded string back onto stack
                for (char c : repeated.toString().toCharArray()) {
                    stack.push(c);
                }
            }
        }

        // Construct final result
        while (!stack.isEmpty()) {
            result.insert(0, stack.pop());
        }

        return result.toString();
    }
}
