package Stack_Queue.Queue;

public class customQueue {
    protected int[] data;

    private static int Default_size = 5;

    protected customQueue() {
        this(Default_size);
    }

    private int end = 0;

    protected customQueue(int size) {
        this.data = new int[size];
    }

    public boolean insert(int number) {
        if (isFull()) {
            System.out.println("Queue is Full");
            return false;
        }
        data[end++] = number;
        return true;

    }

    public int remove() {
        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return -1;
        }
        int number = data[0];
        for (int i = 1; i < end; i++) {
            data[i - 1] = data[i];
        }
        end--;
        return number;
    }

    public void display() {
        int i = 0;
        while (i < end) {
            System.out.print(data[i] + " <- ");
            i++;
        }
        System.out.println("End");
    }

    protected boolean isEmpty() {
        return end == 0 ? true : false;
    }

    protected boolean isFull() {
        return end == data.length ? true : false;
    }

    public int peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return -1;
        }
        return data[0];
    }

    public static void main(String[] args) {
        customQueue obj1 = new customQueue();
        obj1.insert(1);
        obj1.insert(2);
        obj1.insert(3);
        obj1.insert(4);
        obj1.insert(5);
        obj1.display();
        System.out.println(obj1.remove());
        obj1.display();
        System.out.println(obj1.peek());
    }
}
