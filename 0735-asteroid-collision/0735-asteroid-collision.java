
class Solution {
    public int[] asteroidCollision(int[] asteroids) {

        Deque<Integer> stack = new ArrayDeque<>();

        for (int curr : asteroids) {

            boolean alive = true;

            if (curr < 0) {

                while (!stack.isEmpty() && stack.peek() > 0) {

                    if (stack.peek() < -curr) {
                        stack.pop();
                    }
                    else if (stack.peek() == -curr) {
                        stack.pop();
                        alive = false;
                        break;
                    }
                    else {
                        alive = false;
                        break;
                    }
                }
            }

            if (alive) {
                stack.push(curr);
            }
        }

        int[] res = new int[stack.size()];

        for (int i = res.length - 1; i >= 0; i--) {
            res[i] = stack.pop();
        }

        return res;
    }
}
