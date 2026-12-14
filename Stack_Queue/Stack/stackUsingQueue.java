package Stack_Queue.Stack;

import java.util.LinkedList;
import java.util.Queue;

public class stackUsingQueue {
    Queue<Integer> input;
    Queue<Integer> outPut;

    public stackUsingQueue() {
        input = new LinkedList<>();
        outPut = new LinkedList<>();
    }

    public void push(int number) {
        input.add(number);
    }

    public int pop() {
        while (input.size() > 1) {
            outPut.add(input.poll());
        }
        int ans = input.poll();
        Queue<Integer> temp = input;
        input = outPut;
        outPut = temp;
        return ans;
    }

    public int top() {
        while (input.size() > 1) {
            outPut.add(input.poll());

        }
        int result = input.peek();
        outPut.add(input.peek());
        Queue<Integer> tmp = input;
        input = outPut;
        outPut = tmp;
        return result;

    }

    public boolean isEmpty() {
        return input.isEmpty();
    }
}
