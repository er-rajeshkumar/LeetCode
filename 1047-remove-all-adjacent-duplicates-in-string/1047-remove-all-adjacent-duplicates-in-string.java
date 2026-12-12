class Solution {
    public String removeDuplicates(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            // char top = stack.peek();
            if (!stack.isEmpty() && ch == stack.peek()) {
                stack.pop();
            }else{
                stack.push(ch);
            }
        }
        StringBuffer sb = new StringBuffer();
        while(!stack.isEmpty()) {
            sb.insert(0,stack.pop());
        }

        return sb.toString();
    }
}