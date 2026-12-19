package Quetions.StackAndQueue.medium;

import java.util.Stack;
import java.util.Arrays;

public class NextGreaterElement2 {
    public static int[] stackpeek(int[] arr) {
        int[] result = new int[arr.length];
        int n = arr.length;
        // making a decreasing monotonic stack.

        Stack<Integer> stack = new Stack<>();
        for (int i = 2 * (n - 1); i >= 0; i--) {
            int index = i % n;
            while (!stack.isEmpty() && arr[index] >= stack.peek()) {
                stack.pop();
            }
            if (i < n) {
                result[index] = stack.isEmpty() ? -1 : stack.peek();
            }
            stack.push(arr[index]);
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr = { 3, 10, 4, 2, 1, 2, 6, 1, 7, 2, 9 };
        System.out.println(Arrays.toString(NextGreaterElement2.stackpeek(arr)));
    }
}
