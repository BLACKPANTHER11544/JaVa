package Quetions.StackAndQueue.medium;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Stack;

public class NextGreatestELement {
    // t.c -> O(n^2) ,s.c -> O(n)
    public static int[] find(int[] arr) {
        ArrayList<Integer> result = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            int max = arr[i];
            for (int j = i; j < arr.length; j++) {
                if (max < arr[j]) {
                    max = arr[j];
                    break;
                }
            }
            if (max == arr[i]) {
                result.add(-1);
            } else {
                result.add(max);
            }
        }
        // t.c -> O(n),s.c->O(n) for printing hence, can be avoided/excluded.
        int[] ans = new int[result.size()];
        for (int i = 0; i < ans.length; i++) {
            ans[i] = result.get(i);
        }
        return ans;
    }

    // t.c-> O(n), s.c->O(n)
    public static int[] find1(int[] arr) {
        int[] result = new int[arr.length];
        Stack<Integer> stack = new Stack<>();
        int i = arr.length - 1;
        while (i >= 0) {
            while (!stack.isEmpty() && stack.peek() <= arr[i]) {
                stack.pop();
            }
            if (stack.isEmpty()) {
                result[i] = -1;
            } else {
                result[i] = stack.peek();
            }
            stack.push(arr[i]);
            i--;
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr = { 6, 8, 0, 1, 3 };
        System.out.println(Arrays.toString(NextGreatestELement.find1(arr)));
    }
}
