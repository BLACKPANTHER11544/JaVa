package Quetions.StackAndQueue.medium;

import java.util.Arrays;
import java.util.Stack;

public class astroid {
    // t.c -> O(n), s.c->O(n)
    public static int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st = new Stack<>();
        for (int a : asteroids) {
            while (!st.isEmpty() && st.peek() > 0 && a < 0) {
                int sum = a + st.peek();
                if (sum < 0) {
                    st.pop();
                } else if (sum > 0) {
                    a = 0;
                    break;
                } else {
                    st.pop();
                    a = 0;
                }
            }
            if (a != 0) {
                st.push(a);
            }
        }
        int s = st.size();
        int[] result = new int[s];
        int i = s - 1;
        while (!st.isEmpty()) {
            result[i] = st.pop();
            i--;
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, -4, -2 };
        System.out.println(Arrays.toString(astroid.asteroidCollision(arr)));
    }
}
