package Quetions.StackAndQueue.medium;

import java.util.Stack;

public class SumOfSubArraysRange {
    // t.c -> O(n^2) , s.c-> O(1)
    public static long find(int[] nums) {
        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            int max = nums[i];
            int min = nums[i];
            for (int j = i; j < nums.length; j++) {
                max = Math.max(nums[j], nums[i]);
                min = Math.min(nums[j], nums[i]);
                sum += (long) max - min;
            }
        }
        return (long) sum;
    }

    // t.c-> O(n), s.c->O(1)
    public static long find1(int[] arr) {
        return sumOfSubArrayMaximum(arr) - sumOfSubArrayMaximum(arr);
    }

    public static long sumOfSubArrayMaximum(int[] arr) {
        int[] NGL = getNGL(arr);
        int[] NGR = getNGR(arr);
        long sum = 0;
        for (int i = 0; i < arr.length; i++) {
            long lg = i - NGL[i];
            long rg = NGR[i] - i;
            sum += (long) arr[i] * (lg * rg);
        }
        return sum;
    }

    public static long sumOfSubArrayMinimum(int[] arr) {
        int[] NSL = getNSL(arr);
        int[] NSR = getNSR(arr);
        long sum = 0;
        for (int i = 0; i < arr.length; i++) {
            long ls = i - NSL[i];
            long rs = i - NSR[i];
            sum += (long) arr[i] * (ls * rs);
        }
        return sum;
    }

    public static int[] getNSL(int[] arr) {
        int[] result = new int[arr.length];
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < arr.length; i++) {
            while (!st.isEmpty() && arr[st.peek()] > arr[i]) {
                st.pop();
            }

            result[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }

        return result;
    }

    public static int[] getNSR(int[] arr) {
        int[] result = new int[arr.length];
        Stack<Integer> st = new Stack<>();

        for (int i = arr.length - 1; i >= 0; i--) {
            while (!st.isEmpty() && arr[st.peek()] >= arr[i]) {
                st.pop();
            }

            result[i] = st.isEmpty() ? arr.length : st.peek();
            st.push(i);
        }

        return result;
    }

    public static int[] getNGL(int[] arr) {
        int[] result = new int[arr.length];
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < arr.length; i++) {
            while (!st.isEmpty() && arr[st.peek()] < arr[i])
                st.pop();

            result[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }

        return result;
    }

    public static int[] getNGR(int[] arr) {
        int[] result = new int[arr.length];
        Stack<Integer> st = new Stack<>();
        for (int i = arr.length - 1; i >= 0; i--) {
            while (!st.isEmpty() && arr[st.peek()] <= arr[i])
                st.pop();

            result[i] = st.isEmpty() ? arr.length : st.peek();
            st.push(i);
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr = { 1, 3, 3 };
        System.out.println(SumOfSubArraysRange.find(arr));
    }
}

/*
 * Story of this porblem is => (sum of subArrays Maximum) - (sum of subArray
 * minimum); for o(n)
 */