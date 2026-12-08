package Quetions.TwoPointer.medium;

/*
  This problem statement can also be comprehended as LongestSubString with k Zero's, as instead of making a making subtrings of max 1's with flipped zero in a way that they are the maximum in the arr. 

*/
public class MaximumConsicutiveOnes {
    // t.c-> O(n^2) , s.c O(1)
    public static int findOnes(int[] arr, int k) {
        int max = 0;
        for (int i = 0; i < arr.length; i++) {
            int zero = 0;
            for (int j = i; j < arr.length; j++) {
                if (arr[j] == 0) {
                    zero++;
                }
                if (zero <= k) {
                    max = Math.max(max, j - i + 1);
                } else {
                    break;
                }
            }
        }
        return max;
    }

    // t.c -> O(n)+O(n)=>O(2N), s.c -> O(1)
    public static int findOne1(int[] arr, int k) {
        int left = 0;
        int right = 0;
        int max = 0;
        int zero = 0;
        // t.c -> n
        while (right < arr.length) {
            if (arr[right] == 0)
                zero++;
            // t.c -> n (in worst case)
            while (zero > k) {
                if (arr[left] == 0) {
                    zero--;
                }
                left++;
            }
            if (zero <= k) {
                max = Math.max(max, right - left + 1);
            }
            right++;
        }
        return max;
    }

    public static int findOne2(int[] arr, int k) {
        int left = 0;
        int right = 0;
        int zero = 0;
        int max = 0;
        while (right < arr.length) {
            if (arr[right] == 0)
                zero++;
            if (zero > k) {
                if (arr[left] == 0)
                    zero--;
                left++;
            }
            if (zero <= k) {
                max = Math.max(max, right - left + 1);
            }
            right++;
        }
        return max;
    }

    public static void main(String[] args) {
        int[] arr = { 1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0 };
        int k = 3;
        System.out.println(MaximumConsicutiveOnes.findOne1(arr, k));
    }
}
