package Quetions.StackAndQueue.medium;

import java.util.ArrayList;
import java.util.Arrays;

public class NextGreatestELement {
    // t.c -> O(n^2) ,s.c -> O(n)
    public static int[] find(int[] arr) {
        ArrayList<Integer> result = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            int max = arr[i];
            for (int j = i; j < arr.length; j++) {
                if (max < arr[j]) {
                    max = arr[j];
                    break;
                }
            }
            if (max == arr[i]) {
                result.add(-1);
            } else {
                result.add(max);
            }
        }
        // t.c -> O(n),s.c->O(n) for printing hence, can be avoided/excluded.
        int[] ans = new int[result.size()];
        for (int i = 0; i < ans.length; i++) {
            ans[i] = result.get(i);
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] arr = { 6, 8, 0, 1, 3 };
        System.out.println(Arrays.toString(NextGreatestELement.find(arr)));
    }
}
