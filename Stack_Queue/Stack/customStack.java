package Stack_Queue.Stack;

public class customStack {
    private static int defaut_size = 5;
    protected int[] data;
    protected int ptr = -1;

    protected customStack(int size) {
        this.data = new int[size];
    }

    protected customStack() {
        this(defaut_size);
    }

    public boolean push(int number) {
        if (isFull()) {
            System.out.println("Stack is full");
            return false;
        }
        ptr++;
        data[ptr] = number;
        return true;
    }

    public int pop() {
        if (ptr == -1) {
            System.out.println("Stack is Empty");
            return ptr;
        }
        return data[ptr--];
    }

    protected boolean isFull() {
        return ptr == data.length - 1 ? true : false;
    }

    protected void display() {
        int i = 0;
        while (i <= ptr) {
            System.out.print(data[i] + " -> ");
            i++;
        }
        System.out.println("End");
    }

    public int peek() {
        if (ptr == -1) {
            System.out.println("Stack is empty");
            return ptr;
        }
        return data[ptr];
    }

    public static void main(String[] args) {
        customStack obj1 = new customStack();
        obj1.push(1);
        obj1.push(2);
        obj1.push(3);
        obj1.push(4);
        obj1.push(5);
        obj1.display();
        System.out.println(obj1.peek());
    }

}
