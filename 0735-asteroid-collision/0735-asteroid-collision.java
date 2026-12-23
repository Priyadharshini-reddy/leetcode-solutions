import java.util.*;

class Solution {
    public int[] asteroidCollision(int[] asteroids) {

        Stack<Integer> s = new Stack<>();

        if (asteroids.length == 0) return new int[0];

        s.push(asteroids[0]);

        for (int i = 1; i < asteroids.length; i++) {

            int curr = asteroids[i];
            int flag = 0;

            if (!s.isEmpty() && s.peek() > 0 && curr < 0) {

                if (Math.abs(curr) == s.peek()) {
                    s.pop();
                    flag = 1;
                }

                else if (Math.abs(curr) > s.peek()) {

                    while (!s.isEmpty() && s.peek() > 0
                            && Math.abs(curr) > s.peek()) {
                        s.pop();
                    }

                    if (!s.isEmpty() && s.peek() > 0) {

                        if (Math.abs(curr) == s.peek()) {
                            s.pop();
                            flag = 1;
                        }
                        else if (s.peek() > Math.abs(curr)) {
                            flag = 1;
                        }
                    }
                }

                else {
                    flag = 1;
                }
            }

            if (flag == 0) {
                s.push(curr);
            }
        }

        int[] result = new int[s.size()];

        for (int i = 0; i < s.size(); i++) {
            result[i] = s.get(i);
        }

        return result;
    }
}