import java.util.Objects;

public class GSinglyLinkedList<T> {
    static class Node<T> {
        T data;
        Node<T> next;

        Node(T data) {
            this.data = data;
            this.next = null;
        }
    }
    private Node<T> head;
    public boolean isEmpty() {
        return head == null;
    }
    public void insertAtHead(T value) {
        Node<T> newNode = new Node<>(value);
        newNode.next = head;
        head = newNode;
    }

    public void insertAtTail(T value) {
        Node<T> newNode = new Node<>(value);

        if (head == null) {
            head = newNode;
            return;
        }
        Node<T> current = head;
        while (current.next != null) {
            current = current.next;
        }

        current.next = newNode;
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
        newNode.next = current.next;
        current.next = newNode;
    }

    public void insertAfterValue(T targetValue, T newValue) {
        Node<T> current = head;

        while (current != null && !Objects.equals(current.data, targetValue)) {
            current = current.next;
        }

        if (current == null) {
            System.out.println("Target value nahi mili");
            return;
        }

        Node<T> newNode = new Node<>(newValue);
        newNode.next = current.next;
        current.next = newNode;
    }

    public void deleteFromHead() {
        if (head == null) {
            System.out.println("List empty hai");
            return;
        }

        head = head.next;
    }

    public void deleteFromTail() {
        if (head == null) {
            System.out.println("List empty hai");
            return;
        }

        if (head.next == null) {
            head = null;
            return;
        }

        Node<T> current = head;
        while (current.next.next != null) {
            current = current.next;
        }

        current.next = null;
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
        for (int i = 1; i < position - 1 && current != null; i++) {
            current = current.next;
        }

        if (current == null || current.next == null) {
            System.out.println("Invalid position");
            return;
        }

        current.next = current.next.next;
    }

    public void deleteBeforeValue(T targetValue) {
        if (head == null) {
            System.out.println("List empty hai");
            return;
        }

        if (Objects.equals(head.data, targetValue)) {
            System.out.println("Target ke pehle koi node nahi hai");
            return;
        }

        if (head.next != null && Objects.equals(head.next.data, targetValue)) {
            head = head.next;
            return;
        }

        Node<T> beforePrevious = head;
        Node<T> previous = head.next;
        Node<T> current = previous.next;

        while (current != null && !Objects.equals(current.data, targetValue)) {
            beforePrevious = previous;
            previous = current;
            current = current.next;
        }

        if (current == null) {
            System.out.println("Target value nahi mili");
            return;
        }

        beforePrevious.next = current;
    }

    public void display() {
        Node<T> current = head;

        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }

        System.out.println("null");
    }

    public static void main(String[] args) {
        GSinglyLinkedList<Integer> list = new GSinglyLinkedList<>();

        System.out.println("===== SINGLY LINKED LIST DEMO =====");

        System.out.println("\n1. Empty list check:");
        System.out.println("Is list empty? " + list.isEmpty());
        list.display();

        System.out.println("\n2. Insertion at Head: 20");
        list.insertAtHead(20);
        list.display();

        System.out.println("\n3. Insertion at Head: 10");
        list.insertAtHead(10);
        list.display();

        System.out.println("\n4. Insertion at Tail: 40");
        list.insertAtTail(40);
        list.display();

        System.out.println("\n5. Insertion at Position 3: 30");
        list.insertAtPosition(30, 3);
        list.display();

        System.out.println("\n6. Insertion after Value 30: 35");
        list.insertAfterValue(30, 35);
        list.display();

        System.out.println("\n7. Is list empty after insertion?");
        System.out.println("Is list empty? " + list.isEmpty());

        System.out.println("\n8. Deletion from Head");
        list.deleteFromHead();
        list.display();

        System.out.println("\n9. Deletion from Tail");
        list.deleteFromTail();
        list.display();

        System.out.println("\n10. Deletion of Position 2");
        list.deleteAtPosition(2);
        list.display();

        System.out.println("\n11. Deletion before Value 35");
        list.deleteBeforeValue(35);
        list.display();

        System.out.println("\n12. Delete remaining node from Head");
        list.deleteFromHead();
        list.display();

        System.out.println("\n13. Empty list check after all deletions:");
        System.out.println("Is list empty? " + list.isEmpty());
        list.display();

        System.out.println("\n14. Calling deletion methods on an empty list:");
        list.deleteFromHead();
        list.deleteFromTail();
        list.deleteAtPosition(1);
        list.deleteBeforeValue(10);

        System.out.println("\n15. Generic String list example:");
        GenericSinglyLinkedList<String> names = new GenericSinglyLinkedList<>();
        names.insertAtHead("Aman");
        names.insertAtTail("Ravi");
        names.insertAfterValue("Aman", "Neha");
        names.display();
    }
}
