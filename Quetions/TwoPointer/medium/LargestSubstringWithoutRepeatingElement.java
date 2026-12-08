package Quetions.TwoPointer.medium;

import java.util.HashMap;

public class LargestSubstringWithoutRepeatingElement {
    // t.c->O(n) , s.c -> O(1)
    public static int findLength(String s) {
        HashMap<Character, Integer> result = new HashMap<>();
        int left = 0;
        int right = 0;
        int max = 0;
        while (right < s.length()) {
            char current = s.charAt(right);
            if (result.containsKey(current) && result.get(current) >= left) {
                left = result.get(current) + 1;
            }
            result.put(current, right);
            max = Math.max(max, right - left + 1);
            right++;
        }
        return max;
    }

    public static void main(String[] args) {
        String Str = "aaabbbccc";
        System.out.println(LargestSubstringWithoutRepeatingElement.findLength(Str));
    }
}