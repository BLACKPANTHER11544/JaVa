package Quetions.TwoPointer.medium;

import java.util.HashMap;

// this is same as of fruit in the basket question.(quetions/twopointer/medium/fruitinbasket.java)

// t.c -> O(n^2), s.c-> O(k)
public class LongestSubstringWithAtMostKdistinctCharacter {
    public static int findLength(String str, int k) {
        int maxlength = 0;
        for (int i = 0; i < str.length(); i++) {
            HashMap<Character, Integer> result = new HashMap<>();
            for (int j = i; j < str.length(); j++) {
                result.put(str.charAt(j), result.getOrDefault(str.charAt(j), 0) + 1);
                if (result.size() <= k) {
                    maxlength = Math.max(maxlength, j - i + 1);
                } else {
                    break;
                }
            }
        }
        return maxlength;
    }

    // t.c -> O(n+k) , s.c -> O(k);
    public static int findLength1(String str, int k) {
        int left = 0;
        int right = 0;
        int maxlength = 0;
        HashMap<Character, Integer> result = new HashMap<>();
        while (right < str.length()) {
            result.put(str.charAt(right), result.getOrDefault(str.charAt(right), 0) + 1);
            if (result.size() > k) {
                while (result.size() > k) {
                    result.put(str.charAt(left), result.get(str.charAt(left)) - 1);
                    if (result.get(str.charAt(left)) == 0) {
                        result.remove(str.charAt(left));
                    }
                    left++;
                }
            }
            if (result.size() <= k) {
                maxlength = Math.max(maxlength, right - left + 1);
            }
            right++;
        }
        return maxlength;
    }

    public static void main(String[] args) {
        String str = "aababbcaacc";
        int k = 2;
        System.out.println(LongestSubstringWithAtMostKdistinctCharacter.findLength1(str, k));
    }
}
