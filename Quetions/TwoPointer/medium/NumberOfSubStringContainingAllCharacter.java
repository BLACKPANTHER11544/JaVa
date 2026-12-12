package Quetions.TwoPointer.medium;

public class NumberOfSubStringContainingAllCharacter {
    public static boolean contains(int start, int end, String s) {
        boolean hasA = false;
        boolean hasB = false;
        boolean hasC = false;
        for (int i = start; i <= end; i++) {
            if (s.charAt(i) == 'a') {
                hasA = true;
            }
            if (s.charAt(i) == 'b') {
                hasB = true;
            }
            if (s.charAt(i) == 'c') {
                hasC = true;
            }
        }
        return hasA && hasB && hasC;
    }

    // t.c -> worst case=> O(n^3), average case => O(n^2), s.c-> O(1)
    public static int findNumberOfSubstring(String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            for (int j = i; j < s.length(); j++) {
                if (contains(i, j, s)) {
                    count++;
                }
            }
        }
        return count;
    }

    public static int findnumber(String s) {
        int left = 0;
        int right = 0;
        int count = 0;
        while (right < s.length()) {
            if (contains(left, right, s)) {
                count++;
            } else {
                left++;
            }
            right++;
        }
        return count;
    }

    public static void main(String[] args) {
        String str = "abcba";
        System.out.println(NumberOfSubStringContainingAllCharacter.findNumberOfSubstring(str));
        System.out.println(NumberOfSubStringContainingAllCharacter.findnumber(str));
    }
}
