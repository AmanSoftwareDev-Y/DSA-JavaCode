import java.util.Objects;

public class GDoublyLinkedList<T> {

    static class Node<T> {
        T data;
        Node<T> previous;
        Node<T> next;

        Node(T data) {
            this.data = data;
            this.previous = null;
            this.next = null;
        }
    }

    private Node<T> head;
    private Node<T> tail;

    public boolean isEmpty() {
        return head == null;
    }


    public void insertAtHead(T value) {
        Node<T> newNode = new Node<>(value);
        newNode.next = head;

        if (head == null) {
            tail = newNode;
        } else {
            head.previous = newNode;
        }

        head = newNode;
    }


    public void insertAtTail(T value) {
        Node<T> newNode = new Node<>(value);
        newNode.previous = tail;

        if (tail == null) {
            head = newNode;
        } else {
            tail.next = newNode;
        }

        tail = newNode;
    }

    public void insertAtPosition(T value, int position) {
        if (position < 1) {
            System.out.println("Position 1 ya usse badi honi chahiye");
            return;
        }

        if (position == 1) {
            insertAtHead(value);
            return;
        }

        Node<T> current = head;

        for (int i = 1; i < position - 1 && current != null; i++) {
            current = current.next;
        }

        if (current == null) {
            System.out.println("Invalid position");
            return;
        }

        Node<T> newNode = new Node<>(value);
        newNode.previous = current;
        newNode.next = current.next;

        if (current.next != null) {
            current.next.previous = newNode;
        } else {
            tail = newNode;
        }

        current.next = newNode;
    }

    public void insertAfterValue(T targetValue, T newValue) {
        Node<T> current = findFirst(targetValue);

        if (current == null) {
            System.out.println("Target value nahi mili");
            return;
        }

        Node<T> newNode = new Node<>(newValue);
        newNode.previous = current;
        newNode.next = current.next;

        if (current.next != null) {
            current.next.previous = newNode;
        } else {
            tail = newNode;
        }

        current.next = newNode;
    }


    public void deleteFromHead() {
        if (head == null) {
            System.out.println("List empty hai");
            return;
        }

        head = head.next;

        if (head == null) {
            tail = null;
        } else {
            head.previous = null;
        }
    }

    public void deleteFromTail() {
        if (tail == null) {
            System.out.println("List empty hai");
            return;
        }

        tail = tail.previous;

        if (tail == null) {
            head = null;
        } else {
            tail.next = null;
        }
    }


    public void deleteAtPosition(int position) {
        if (head == null) {
            System.out.println("List empty hai");
            return;
        }

        if (position < 1) {
            System.out.println("Position 1 ya usse badi honi chahiye");
            return;
        }

        if (position == 1) {
            deleteFromHead();
            return;
        }

        Node<T> current = head;

        for (int i = 1; i < position && current != null; i++) {
            current = current.next;
        }

        if (current == null) {
            System.out.println("Invalid position");
            return;
        }

        unlink(current);
    }


    public void deleteBeforeValue(T targetValue) {
        Node<T> target = findFirst(targetValue);

        if (target == null) {
            System.out.println("Target value nahi mili");
            return;
        }

        if (target.previous == null) {
            System.out.println("Target ke pehle koi node nahi hai");
            return;
        }

        unlink(target.previous);
    }

    private Node<T> findFirst(T targetValue) {
        Node<T> current = head;

        while (current != null) {
            if (Objects.equals(current.data, targetValue)) {
                return current;
            }
            current = current.next;
        }

        return null;
    }

    private void unlink(Node<T> node) {
        if (node.previous == null) {
            deleteFromHead();
            return;
        }

        if (node.next == null) {
            deleteFromTail();
            return;
        }

        node.previous.next = node.next;
        node.next.previous = node.previous;
    }

    public void displayForward() {
        Node<T> current = head;

        while (current != null) {
            System.out.print(current.data + " <-> ");
            current = current.next;
        }

        System.out.println("null");
    }

    public void displayBackward() {
        Node<T> current = tail;

        while (current != null) {
            System.out.print(current.data + " <-> ");
            current = current.previous;
        }

        System.out.println("null");
    }

    public static void main(String[] args) {
        GDoublyLinkedList<Integer> list = new GDoublyLinkedList<>();

        System.out.println("===== DOUBLY LINKED LIST DEMO =====");

        System.out.println("\n1. Empty list check:");
        System.out.println("Is list empty? " + list.isEmpty());
        list.displayForward();

        System.out.println("\n2. Insertion at Head: 20");
        list.insertAtHead(20);
        list.displayForward();

        System.out.println("\n3. Insertion at Head: 10");
        list.insertAtHead(10);
        list.displayForward();

        System.out.println("\n4. Insertion at Tail: 40");
        list.insertAtTail(40);
        list.displayForward();

        System.out.println("\n5. Insertion at Position 3: 30");
        list.insertAtPosition(30, 3);
        list.displayForward();

        System.out.println("\n6. Insertion after Value 30: 35");
        list.insertAfterValue(30, 35);
        list.displayForward();

        System.out.println("\n7. Forward traversal:");
        list.displayForward();

        System.out.println("\n8. Backward traversal:");
        list.displayBackward();

        System.out.println("\n9. Deletion from Head");
        list.deleteFromHead();
        list.displayForward();

        System.out.println("\n10. Deletion from Tail");
        list.deleteFromTail();
        list.displayForward();

        System.out.println("\n11. Deletion of Position 2");
        list.deleteAtPosition(2);
        list.displayForward();

        System.out.println("\n12. Deletion before Value 35");
        list.deleteBeforeValue(35);
        list.displayForward();

        System.out.println("\n13. Delete remaining node from Head");
        list.deleteFromHead();
        list.displayForward();

        System.out.println("\n14. Empty list check after all deletions:");
        System.out.println("Is list empty? " + list.isEmpty());
        list.displayForward();

        System.out.println("\n15. Generic String list example:");
        GDoublyLinkedList<String> names = new GDoublyLinkedList<>();
        names.insertAtHead("Aman");
        names.insertAtTail("Ravi");
        names.insertAfterValue("Aman", "Neha");
        names.displayForward();
        names.displayBackward();
    }
}
