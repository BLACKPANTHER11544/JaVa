package Quetions.Greedy.medium;

import java.util.Arrays;

// t.c -> O(n(logn)) , s.c -> O(1)
public class NonOverLappingInterval {
    public static int MaximumIntervals(int[][] arr) {
        if (arr.length == 0) {
            return 0;
        }
        Arrays.sort(arr, (a, b) -> Integer.compare(a[1], b[1]));
        int count = 1;
        int lastEnd = arr[0][1];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i][0] >= lastEnd) {
                count++;
                lastEnd = arr[i][1];
            }
        }
        return arr.length - count;
    }

    public static void main(String[] args) {
        int[][] arr = { { 1, 2 }, { 2, 3 }, { 3, 4 }, { 1, 3 } };
        System.out.println(NonOverLappingInterval.MaximumIntervals(arr));
    }
}