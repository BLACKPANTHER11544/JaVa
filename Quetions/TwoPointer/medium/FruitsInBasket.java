package Quetions.TwoPointer.medium;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class FruitsInBasket {
    // t.c -> O(n^2) , s.c -> O(k) ;
    public static int findLength(int[] arr) {
        int maxlength = 0;
        for (int i = 0; i < arr.length; i++) {
            Set<Integer> result = new HashSet<>();
            for (int j = i; j < arr.length; j++) {
                result.add(arr[j]);
                if (result.size() <= 2) {
                    maxlength = Math.max(maxlength, j - i + 1);
                } else {
                    break;
                }
            }
        }
        return maxlength;
    }

    // t.c-> O(n+k), s.c-> O(k)
    public static int findLength1(int[] arr) {
        int left = 0;
        int right = 0;
        int max = 0;
        HashMap<Integer, Integer> result = new HashMap<>();
        // t.c -> O(n)
        while (right < arr.length) {
            // here is a little mistake, as we are doing putIfAbsent(), as if we continue to
            // do this. this let the frequency to get incremented. hence we should be using
            // put() only. see that in findLength2(int[] arr) method.
            result.putIfAbsent(arr[right], result.getOrDefault(arr[right], 0) + 1);
            // if (result.size() > 2) {
            // t.c -> O(k)
            while (result.size() > 2) {
                result.put(arr[left], result.get(arr[left]) - 1);
                if (result.get(arr[left]) == 0) {
                    result.remove(arr[left]);
                }
                left++;
            }
            // }
            if (result.size() <= 2) {
                max = Math.max(max, right - left + 1);
            }
            right++;
        }
        return max;
    }

    // t.c-> O(n+k), s.c-> O(k)
    public static int findLength2(int[] arr) {
        int left = 0;
        int right = 0;
        int max = 0;
        HashMap<Integer, Integer> result = new HashMap<>();
        // t.c -> O(n)
        while (right < arr.length) {
            result.put(arr[right], result.getOrDefault(arr[right], 0) + 1);
            // t.c-> O(k)
            while (result.size() > 2) {
                result.put(arr[left], result.get(arr[left]) - 1);
                if (result.get(arr[left]) == 0) {
                    result.remove(arr[left]);
                }
                left++;
            }
            if (result.size() <= 2) {
                max = Math.max(max, right - left + 1);
            }
            right++;
        }
        return max;
    }

    public static void main(String[] args) {
        int[] arr = { 1, 2, 1 };
        System.out.println(FruitsInBasket.findLength1(arr));
    }
}
