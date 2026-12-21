package Quetions.StackAndQueue.medium;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class sumOfSubArraysMinimums {
    // t.c -> O(n^2) ,s.c -> O(1)
    public static int find(int[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            int minimum = Integer.MAX_VALUE;
            for (int j = i; j < arr.length; j++) {
                minimum = Math.min(minimum, arr[j]);
                sum += minimum;
            }
        }
        return sum;

    }

    public static int[] getNSL(int[] arr, int n) {
        int[] result = new int[n];
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && arr[st.peek()] > arr[i]) {
                st.pop();
            }

            result[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }

        return result;
    }

    public static int[] getNSR(int[] arr, int n) {
        int[] result = new int[n];
        Stack<Integer> st = new Stack<>();

        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && arr[st.peek()] >= arr[i]) {
                st.pop();
            }

            result[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }

        return result;
    }

    public static int find1(int[] arr) {
        int n = arr.length;

        int[] NSL = getNSL(arr, n);
        int[] NSR = getNSR(arr, n);

        long sum = 0;
        int M = 1000000007;

        for (int i = 0; i < n; i++) {
            long d1 = i - NSL[i];
            long d2 = NSR[i] - i;

            long totalWaysForIMin = d1 * d2;
            long sumIInTotalWays = arr[i] * totalWaysForIMin;

            sum = (sum + sumIInTotalWays) % M;
        }

        return (int) sum;
    }

    public static void main(String[] args) {
        int[] arr = { 3, 1, 2, 5 };
        System.out.println(sumOfSubArraysMinimums.find1(arr));
    }
}
