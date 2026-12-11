package Quetions.TwoPointer.medium;

import java.util.HashMap;
import java.util.Map;

// t.c-> O(n^2)+O(n)+O(n)=> O(n^2), s,c -> O(n)
public class LongestRepeatingCharacterReplacement {
    public static int findLength(String str, int k) {
        HashMap<Character, Integer> result = new HashMap<>();
        // t.c-> O(n)
        for (int i = 0; i < str.length(); i++) {
            result.put(str.charAt(i), result.getOrDefault(str.charAt(i), 0) + 1);
        }
        char minChar = '\0';
        int minFreq = Integer.MAX_VALUE;
        // t.c -> O(n)
        for (Map.Entry<Character, Integer> entry : result.entrySet()) {
            if (entry.getValue() < minFreq) {
                minFreq = entry.getValue();
                minChar = entry.getKey();
            }
        }

        int max = 0;
        // t.c -> O(n^2)
        for (int i = 0; i < str.length(); i++) {
            int zero = 0;
            for (int j = i; j < str.length(); j++) {
                if (str.charAt(j) == minChar) {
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

    public static void main(String[] args) {
        String str = "AABABBA";
        int k = 1;
        System.out.println(LongestRepeatingCharacterReplacement.findLength(str, k));
    }
}
