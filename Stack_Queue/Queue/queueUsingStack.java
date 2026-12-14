package Stack_Queue.Queue;

import Stack_Queue.Queue.StackQueue;

// t.c -> O(1) (amortised), s.c -> O(n);
public class queueUsingStack {
    protected StackQueue first;
    protected StackQueue second;

    public queueUsingStack() {
        first = new StackQueue();
        second = new StackQueue();
    }

    public queueUsingStack(int size) {
        first = new StackQueue(size);
        second = new StackQueue(size);
    }

    public void insert(int number) {
        first.push(number);
    }

    public int remove() {
        if (first.isEmpty() && second.isEmpty()) {
            System.out.println("Queue is empty");
            return Integer.MIN_VALUE;
        }
        if (!second.isEmpty()) {
            return second.pop();
        } else {
            while (!first.isEmpty()) {
                second.push(first.pop());
            }
            return second.pop();
        }
    }

    public boolean isEmpty() {
        return first.isEmpty() && second.isEmpty();
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }
        for (int i = second.end - 1; i >= 0; i--) {
            System.out.print(second.data[i] + " -> ");
        }
        System.out.println("END");
    }

    public static void main(String[] args) {
        queueUsingStack queue = new queueUsingStack();
        queue.insert(10);
        queue.insert(20);
        queue.insert(30);
        queue.insert(40);

        queue.display();

        System.out.println("Removed: " + queue.remove());
        System.out.println("Removed: " + queue.remove());

        queue.display();
    }
}
