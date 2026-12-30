package Quetions.StackAndQueue.medium;

import java.util.Arrays;
import java.util.Stack;

public class nextSmallestElement {
    // t.c -> O(n^2) ,s.c -> O(n)
    public static int[] find(int[] arr) {
        int[] result = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j++) {
                if (arr[j] < arr[i]) {
                    result[i] = arr[j];
                    break;
                } else {
                    result[i] = -1;
                }
            }
        }
        return result;
    }

    // t,c -> O(n), s.c-> O(n)
    public static int[] find1(int[] arr) {
        Stack<Integer> stk = new Stack<>();
        int[] result = new int[arr.length];
        for (int i = arr.length - 1; i >= 0; i--) {
            while (!stk.isEmpty() && stk.peek() > arr[i]) {
                stk.pop();
            }
            if (stk.isEmpty()) {
                result[i] = -1;
            } else {
                result[i] = stk.peek();
            }
            stk.push(arr[i]);
        }
        return result;

    }

    public static void main(String[] args) {
        int[] arr = { 4, 8, 5, 2, 25 };
        System.out.println(Arrays.toString(nextSmallestElement.find1(arr)));
    }
}

// stack = [2], stk.peek()<arr[i] ? stk.push(arr[i]) :
// stk.pop()) ;
// result = []

// c2,5,2,-1,-1