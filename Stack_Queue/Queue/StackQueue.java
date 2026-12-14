package Stack_Queue.Queue;

public class StackQueue {
    protected int[] data;
    protected int end = 0;
    protected static int default_size = 5;

    public StackQueue() {
        this(default_size);
    }

    public StackQueue(int size) {
        this.data = new int[size];
    }

    public boolean push(int number) {
        if (isFull()) {
            int[] temp = new int[data.length * 2];
            for (int i = 0; i < data.length; i++) {
                temp[i] = data[i];
            }
            data = temp;
        }
        data[end] = number;
        end++;
        return true;
    }

    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return Integer.MIN_VALUE;
        }
        int number = data[end];
        end--;
        return number;
    }

    public boolean isEmpty() {
        return end == 0 ? true : false;
    }

    public boolean isFull() {
        return end == data.length ? true : false;
    }

    public void display() {
        int i = 0;
        while (i < end) {
            System.out.print(data[i] + " -> ");
            i++;
        }
        System.out.println("end");
    }

    public static void main(String[] args) {
        StackQueue obj1 = new StackQueue();
        obj1.push(1);
        obj1.push(2);
        obj1.push(3);
        obj1.push(4);
        obj1.push(5);
        obj1.push(6);
        obj1.push(7);
        obj1.display();
        obj1.pop();
        obj1.display();
    }

}
