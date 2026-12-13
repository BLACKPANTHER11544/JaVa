package Stack_Queue.Queue;

public class dynamicQueue extends customQueue {

    public dynamicQueue() {
        super();
    }

    public dynamicQueue(int size) {
        super(size);
    }

    @Override
    public boolean insert(int number) {
        if (super.isFull()) {
            int[] temp = new int[data.length * 2];
            for (int i = 0; i < data.length; i++) {
                temp[i] = data[i];
            }
            data = temp;
        }
        return super.insert(number);
    }

    public static void main(String[] args) {
        dynamicQueue obj1 = new dynamicQueue();
        obj1.insert(12);
        obj1.insert(14);
        obj1.insert(15);
        obj1.insert(13);
        obj1.insert(189);
        obj1.insert(163);
        obj1.insert(153);
        obj1.display();
        obj1.remove();
        obj1.display();
        obj1.peek();
    }
}
