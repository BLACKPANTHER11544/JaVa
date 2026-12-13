package Stack_Queue.Stack;

public class dynamicStack extends customStack {
    protected dynamicStack() {
        super();
    }

    protected dynamicStack(int size) {
        super(size);
    }

    @Override
    public boolean push(int number) {
        if (super.isFull()) {
            int[] temp = new int[data.length * 2];
            for (int i = 0; i < data.length; i++) {
                temp[i] = data[i];
            }
            data = temp;
        }

        return super.push(number);
    }

    public static void main(String[] args) {
        dynamicStack obj1 = new dynamicStack();
        obj1.push(11);
        obj1.push(52);
        obj1.push(39);
        obj1.push(45);
        obj1.push(35);
        obj1.display();
        obj1.pop();
    }

}
