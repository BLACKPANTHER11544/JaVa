package Quetions.Greedy.medium;

public class jumpGame {
    // t.c -> O(n), s.c-> O(1)
    public static boolean game(int[] arr) {
        int maxJump = 0;
        for (int i = 0; i < arr.length; i++) {
            if (maxJump < i) {
                return false;
            }
            maxJump = Math.max(maxJump, i + arr[i]);
            if (maxJump >= arr.length - 1) {
                return true;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[] arr = { 3, 2, 1, 0, 4 };
        System.out.println(jumpGame.game(arr));
    }
}
