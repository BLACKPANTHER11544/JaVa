package Quetions.StackAndQueue.medium;

import java.util.Stack;

public class BalancedParenthesis {
    // t.c -> O(n), s.c ->O(1), Note this isn't correct as it gives true for
    // ([[]{}]}{), catch this is not balanced(ordered)
    public static boolean check(String str) {
        int sum = 0;
        int i = 0;
        while (i < str.length()) {
            if (str.charAt(i) == '(') {
                sum += 1;
            } else if (str.charAt(i) == '{') {
                sum += 2;
            } else if (str.charAt(i) == '[') {
                sum += 3;
            } else if (str.charAt(i) == ')') {
                sum -= 1;
            } else if (str.charAt(i) == '}') {
                sum -= 2;
            } else if (str.charAt(i) == ']') {
                sum -= 3;
            } else {
                sum += 0;
            }
            i++;
        }
        return sum == 0 ? true : false;
    }

    // t.c -> O(n), s.c-> O(n)
    public static boolean check1(String str) {
        Stack<Character> result = new Stack<>();
        int i = 0;
        while (i < str.length()) {
            char ch = str.charAt(i);
            if (ch == '(' || ch == '{' || ch == '[') {
                result.push(ch);
            } else if (ch == ')' || ch == '}' || ch == ']') {
                if (result.isEmpty()) {
                    return false;
                }
                char top = result.peek();
                if ((ch == ')' && top == '(') || (ch == '}' && top == '{') || (ch == ']' &&
                        top == '[')) {
                    result.pop();
                } else {
                    return false;
                }
            }
            i++;

        }
        return result.isEmpty();
    }

    public static void main(String[] args) {
        String str = "[]({][)}{}";
        System.out.println(BalancedParenthesis.check1(str));
    }
}
