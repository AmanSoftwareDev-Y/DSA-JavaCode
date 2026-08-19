import java.util.NoSuchElementException;

public class StackImplementations {


    public interface Stack<T> {
        void push(T value);
        T pop();
        T peek();
        boolean isEmpty();
        int size();
        void display();
    }


    public static class DynamicArrayStack<T> implements Stack<T> {
        private Object[] elements;
        private int top;

        public DynamicArrayStack() {
            this(4);
        }

        public DynamicArrayStack(int initialCapacity) {
            if (initialCapacity < 1) {
                initialCapacity = 1;
            }

            elements = new Object[initialCapacity];
            top = -1;
        }

        @Override
        public void push(T value) {
            if (top == elements.length - 1) {
                resize(elements.length * 2);
            }

            elements[++top] = value;
        }

        @Override
        @SuppressWarnings("unchecked")
        public T pop() {
            if (isEmpty()) {
                throw new NoSuchElementException("Stack empty hai");
            }

            T removedValue = (T) elements[top];
            elements[top] = null;
            top--;
            return removedValue;
        }

        @Override
        @SuppressWarnings("unchecked")
        public T peek() {
            if (isEmpty()) {
                throw new NoSuchElementException("Stack empty hai");
            }

            return (T) elements[top];
        }

        @Override
        public boolean isEmpty() {
            return top == -1;
        }

        @Override
        public int size() {
            return top + 1;
        }

        private void resize(int newCapacity) {
            Object[] newElements = new Object[newCapacity];

            for (int i = 0; i <= top; i++) {
                newElements[i] = elements[i];
            }

            elements = newElements;
        }

        @Override
        public void display() {
            System.out.print("Top -> ");

            for (int i = top; i >= 0; i--) {
                System.out.print(elements[i] + " -> ");
            }

            System.out.println("null");
        }
    }


    public static class LinkedListStack<T> implements Stack<T> {
        private static class Node<T> {
            T data;
            Node<T> next;

            Node(T data) {
                this.data = data;
                this.next = null;
            }
        }

        private Node<T> top;
        private int count;

        @Override
        public void push(T value) {
            Node<T> newNode = new Node<>(value);
            newNode.next = top;
            top = newNode;
            count++;
        }

        @Override
        public T pop() {
            if (isEmpty()) {
                throw new NoSuchElementException("Stack empty hai");
            }

            T removedValue = top.data;
            top = top.next;
            count--;
            return removedValue;
        }

        @Override
        public T peek() {
            if (isEmpty()) {
                throw new NoSuchElementException("Stack empty hai");
            }

            return top.data;
        }

        @Override
        public boolean isEmpty() {
            return top == null;
        }

        @Override
        public int size() {
            return count;
        }

        @Override
        public void display() {
            System.out.print("Top -> ");

            Node<T> current = top;

            while (current != null) {
                System.out.print(current.data + " -> ");
                current = current.next;
            }

            System.out.println("null");
        }
    }

    public static void main(String[] args) {
        System.out.println("===== STACK USING DYNAMIC ARRAY =====");

        Stack<Integer> arrayStack = new DynamicArrayStack<>(2);

        System.out.println("Is stack empty? " + arrayStack.isEmpty());

        System.out.println("\nPush 10, 20, 30, 40:");
        arrayStack.push(10);
        arrayStack.push(20);
        arrayStack.push(30); // Array automatically resize hoga
        arrayStack.push(40);
        arrayStack.display();

        System.out.println("Peek: " + arrayStack.peek());
        System.out.println("Size: " + arrayStack.size());

        System.out.println("Pop: " + arrayStack.pop());
        arrayStack.display();

        System.out.println("Pop: " + arrayStack.pop());
        arrayStack.display();

        System.out.println("\n===== STACK USING LINKED LIST =====");

        Stack<String> linkedStack = new LinkedListStack<>();

        System.out.println("Is stack empty? " + linkedStack.isEmpty());

        System.out.println("\nPush Aman, Ravi, Neha:");
        linkedStack.push("Aman");
        linkedStack.push("Ravi");
        linkedStack.push("Neha");
        linkedStack.display();

        System.out.println("Peek: " + linkedStack.peek());
        System.out.println("Size: " + linkedStack.size());

        System.out.println("Pop: " + linkedStack.pop());
        linkedStack.display();

        System.out.println("Pop: " + linkedStack.pop());
        linkedStack.display();

        System.out.println("\nBoth stack implementations use the same Stack<T> interface.");
    }
}
