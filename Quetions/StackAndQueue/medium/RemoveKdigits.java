package Quetions.StackAndQueue.medium;

import java.util.Arrays;
import java.util.Stack;

public class RemoveKdigits {
    // this coild have been correct but the catch is we can't change the order of
    // String.
    // t.c -> O(nlogn), s.c -> O(1)
    public static String find(String str, int k) {
        int[] numbers = new int[str.length()];
        int i = 0;
        // O(n)
        for (char ch : str.toCharArray()) {
            numbers[i] = (int) (ch - '0');
            i++;
        }
        System.out.println(Arrays.toString(numbers));
        // O(nlogn)
        Arrays.sort(numbers);
        System.out.println(Arrays.toString(numbers));
        int number = 0;
        // O(n-k)
        for (int j = 0; j < numbers.length - k; j++) {
            number = number * 10 + numbers[j];
        }
        System.out.println(number);
        return number + "";
    }

    // t.c-> O(n) ,s.c-> O(n)
    public static String find1(String str, int k) {
        int[] number = new int[str.length()];
        Stack<Integer> stk = new Stack<>();
        int i = 0;
        for (char ch : str.toCharArray()) {
            number[i] = (int) (ch - '0');
            i++;
        }
        stk.push(number[0]);
        for (int j = 1; j < number.length; j++) {
            while (!stk.isEmpty() && k > 0 && stk.peek() > number[j]) {
                stk.pop();
                k--;
            }
            stk.push(number[j]);
        }
        while (k > 0 && !stk.isEmpty()) {
            stk.pop();
            k--;
        }
        StringBuilder result = new StringBuilder();
        for (int digit : stk) {
            result.append(digit);
        }
        while (result.length() > 0 && result.charAt(0) == '0') {
            result.deleteCharAt(0);
        }

        return result.length() == 0 ? "0" : result.toString();
    }

    public static void main(String[] args) {
        String str = "1002991";
        int k = 3;
        System.out.println(RemoveKdigits.find1(str, k));
        // RemoveKdigits.find1(str, k);
    }
}
// 4589 1589 1289 1249 1245
