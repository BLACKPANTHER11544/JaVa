package Quetions.Greedy.medium;

import java.util.Arrays;

// t.c -> n+n = 2n = O(n), s.c -> O(n);
public class minimumplatformfortrain {
    public static int number_of_platform(int[] arr, int[] arr1) {
        int n = arr.length;
        int[][] result = new int[n][2];
        for (int i = 0; i < result.length; i++) {
            result[i][0] = arr[i];
            result[i][1] = arr1[i];
        }
        Arrays.sort(result, (a, b) -> Integer.compare(a[1], b[1]));
        System.out.println(Arrays.deepToString(result));
        int count = 1;
        int i = 1;
        int currentStart = result[0][0];
        int currentEnd = result[0][1];
        while (i < n) {
            if (currentEnd <= result[i][0]) {
                count++;
                currentEnd = result[i][1];
                currentStart = result[i][0];
                i++;
            } else {
                currentEnd = result[i][1];
                currentStart = result[i][0];
                i++;
            }
        }
        return count;
    }

    public static int platform1(int[] arr, int[] arr1) {
        int n = arr.length;
        Arrays.sort(arr);
        Arrays.sort(arr1);
        int i = 0;
        int j = 0;
        int platforms = 0;
        int maxPlatforms = 0;
        while (i < n && j < n) {
            if (arr[i] <= arr1[j]) {
                platforms++;
                maxPlatforms = Math.max(maxPlatforms, platforms);
                i++;
            } else {
                platforms--;
                j++;

            }
        }
        return maxPlatforms;
    }

    public static void main(String[] args) {
        int[] arrivalTime = { 900, 1100, 1235 };
        int[] departureTime = { 1000, 1200, 1240 };
        int ans = minimumplatformfortrain.platform1(arrivalTime, departureTime);
        System.out.println(ans);
    }
}
