package Quetions.TwoPointer.medium;

public class MaximumScoreCard {
    // t.c -> O(k), s.c -> O(1), not correct for large arr and k. but optimal for
    // small arr and k.
    public static int socreCard(int[] arr, int k) {
        int start = 0;
        int end = arr.length - 1;
        int i = 0;
        int score = 0;
        while (i < k) {
            if (arr[start] >= arr[end]) {
                score += arr[start];
                start++;
                i++;
            } else {
                score += arr[end];
                end--;
                i++;
            }
        }
        return score;
    }

    // t.c -> O(n)+O(k) => O(n), s.c-> O(1)
    public static int socrecard1(int[] arr, int k) {
        int n = arr.length;
        int score = 0;
        for (int i = 0; i < k; i++) {
            score += arr[i];
        }
        int maxScore = score;
        int right = n - 1;
        for (int i = k - 1; i >= 0; i--) {
            score -= arr[i];
            score += arr[right];
            right--;
            maxScore = Math.max(maxScore, score);
        }
        return maxScore;
    }

    public static void main(String[] args) {
        int[] arr = { 5, 4, 1, 8, 7, 1, 3 };
        int k = 3;
        System.out.println(MaximumScoreCard.socrecard1(arr, k));
    }
}
