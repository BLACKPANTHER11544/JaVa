package Quetions.Greedy.medium;

import java.util.Arrays;

public class shortJobFirst {
    // t.c -> O(nlogn), s.c -> O(1);
    public static int sjf(int[] arr) {
        Arrays.sort(arr);
        int waitingTime = 0;
        int executionTime = 0;
        for (int i = 0; i < arr.length; i++) {
            waitingTime += executionTime;
            executionTime = arr[i];
        }
        return waitingTime;
    }

    public static void main(String[] args) {
        int[] arr = { 4, 1, 3, 7, 2 };
        System.out.println(shortJobFirst.sjf(arr));
    }
}

/*
 * sjf => execute the job with the shortest burst-time(execution time).
 */