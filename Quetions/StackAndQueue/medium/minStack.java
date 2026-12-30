package Quetions.StackAndQueue.medium;

public class minStack {
    protected int defaut_size = 5;
    protected int[] data;
    protected int ptr = -1;

    minStack(int size) {
        data = new int[size];
    }

    minStack() {
        data = new int[defaut_size];
    }

    public boolean push(int value) {
        if (isFull()) {
            int[] temp = new int[data.length * 2];
            for (int i = 0; i < data.length; i++) {
                temp[i] = data[i];
            }
            data = temp;
        }
        if (ptr == -1) {

        }
        ptr++;
        data[ptr] = value;
        return true;
    }

    public int pop() {
        if (ptr == -1) {
            System.out.println("Stack is Empty");
            return Integer.MIN_VALUE;
        } else {
            int removed_number = data[ptr];
            ptr--;
            return removed_number;
        }
    }

    public int top() {
        if (ptr == -1) {
            System.out.println("Stack is Empty");
            return Integer.MIN_VALUE;
        } else {
            int removed_number = data[ptr];
            return removed_number;
        }
    }

    // t.c O(n) , use Stack and get O(1).
    public int minimum() {
        if (ptr == -1) {
            System.out.println("Stack is Empty");
            return Integer.MIN_VALUE;
        } else {
            int mini = Integer.MAX_VALUE;
            for (int i = 0; i <= ptr; i++) {
                mini = Math.min(data[i], mini);
            }
            return mini;
        }
    }

    protected void display() {
        int i = 0;
        while (i <= ptr) {
            System.out.print(data[i] + " -> ");
            i++;
        }
        System.out.println("End");
    }

    public boolean isFull() {
        return ptr == data.length - 1 ? true : false;
    }

    public static void main(String[] args) {
        minStack obj1 = new minStack();
        obj1.push(1);
        obj1.push(2);
        obj1.push(3);
        obj1.push(4);
        obj1.push(5);
        obj1.push(-1);
        obj1.display();
        System.out.println(obj1.top());
        // obj1.pop();
        obj1.display();

        System.out.println(obj1.minimum());

    }
}
