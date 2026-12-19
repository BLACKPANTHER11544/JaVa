package Quetions.StackAndQueue.medium;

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

    public static void main(String[] args) {
        int[] arr = { 3, 1, 2, 5 };
        System.out.println(sumOfSubArraysMinimums.find(arr));
    }
}
