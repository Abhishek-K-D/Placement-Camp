import java.util.Arrays;

class leaningstack {
    private static final int[] stack = new int[100];
    private static int counter = 0;

    static void push(int value) {
        if (counter < stack.length) {
            stack[counter] = value;
            counter++;
        } else {
            throw new IllegalStateException("Stack Overflow....");
        }
    }

    static int pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack Underflow.");
        }
        return stack[--counter];
    }

    static int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty.");
        }
        return stack[counter - 1];
    }

    static boolean isEmpty() {
        return counter == 0;
    }

    static int size() {
        return counter;
    }

    private static void printStack() {
        System.out.println(Arrays.toString(Arrays.copyOf(stack, counter)));
    }

    public static void main(String[] args) {
        push(10);
        push(20);
        push(30);
        push(45);
        System.out.print("Stack: ");
        printStack();
        System.out.println("Top: " + peek());
        System.out.println("Removed: " + pop());
        System.out.println("Size: " + size());
        System.out.print("Stack after pop: ");
        printStack();
    }
}