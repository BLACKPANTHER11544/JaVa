package Quetions.Greedy.medium;

import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

// t.c-> nlogn+n=> nlogn s.c-> O(n);  
public class mergeIntervals {
    public static List<List<Integer>> merge(int[][] arr) {
        // n
        List<List<Integer>> result = new ArrayList<>();
        // nlogn
        Arrays.sort(arr, (a, b) -> Integer.compare(a[0], b[0]));
        int i = 1;
        int currentStart = arr[0][0];
        int currentEnd = arr[0][1];
        // n
        while (i < arr.length) {
            if (currentEnd >= arr[i][0]) {
                currentEnd = arr[i][1];
                i++;
            } else {
                result.add(Arrays.asList(currentStart, currentEnd));
                currentStart = arr[i][0];
                currentEnd = arr[i][1];
                i++;
            }
        }
        result.add(Arrays.asList(currentStart, currentEnd));
        return result;
    }

    public static void main(String[] args) {
        int[][] arr = { { 1, 3 }, { 2, 6 }, { 8, 10 }, { 15, 18 } };
        System.out.println(mergeIntervals.merge(arr));
    }

}