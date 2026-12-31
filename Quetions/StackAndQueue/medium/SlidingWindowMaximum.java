package Quetions.StackAndQueue.medium;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Stack;

public class SlidingWindowMaximum {
    // t.c -> O(arr.length−k+1)×k, s.c -> O(arr.length - k + 1)
    public static ArrayList<Integer> find(int[] arr, int k) {
        int left = 0;
        int right = k - 1;
        ArrayList<Integer> result = new ArrayList<>();
        while (right < arr.length) {
            int max = Integer.MIN_VALUE;
            for (int i = left; i <= right; i++) {
                max = Math.max(max, arr[i]);
            }
            result.add(max);
            left++;
            right++;
        }
        return result;
    }

    // t.c-> O(n), s.c-> O(k)
    public static int[] find1(int[] nums, int k) {
        ArrayDeque<Integer> q = new ArrayDeque<>();
        int i = 0, j = 0, ptr = 0;
        int n = nums.length;
        int[] res = new int[n - k + 1];
        while (j < n) {
            while (!q.isEmpty() && q.peekLast() < nums[j]) {
                q.pollLast();
            }
            q.add(nums[j]);
            if (j - i + 1 < k) {
                j++;
            } else if (j - i + 1 == k) {
                res[ptr++] = q.peek();
                if (nums[i] == q.peek()) {
                    q.pollFirst();
                }
                i++;
                j++;
            }
        }

        return res;
    }

    public static void main(String[] args) {
        int[] arr = { 4, 0, -1, 3, 5, 3, 6, 8 };
        int k = 3;
        System.out.println(SlidingWindowMaximum.find1(arr, k));
    }
}
