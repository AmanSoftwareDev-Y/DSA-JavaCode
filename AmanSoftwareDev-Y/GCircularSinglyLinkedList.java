import java.util.Objects;

public class GCircularSinglyLinkedList<T> {

    static class Node<T> {
        T data;
        Node<T> next;

        Node(T data) {
            this.data = data;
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

        if (head == null) {
            head = newNode;
            tail = newNode;
            newNode.next = head;
            return;
        }

        newNode.next = head;
        tail.next = newNode;
        head = newNode;
    }


    public void insertAtTail(T value) {
        Node<T> newNode = new Node<>(value);

        if (head == null) {
            head = newNode;
            tail = newNode;
            newNode.next = head;
            return;
        }

        newNode.next = head;
        tail.next = newNode;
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

        Node<T> previous = nodeAtPosition(position - 1);

        if (previous == null) {
            System.out.println("Invalid position");
            return;
        }

        Node<T> newNode = new Node<>(value);
        newNode.next = previous.next;
        previous.next = newNode;

        if (previous == tail) {
            tail = newNode;
        }
    }


    public void insertAfterValue(T targetValue, T newValue) {
        Node<T> current = findFirst(targetValue);

        if (current == null) {
            System.out.println("Target value nahi mili");
            return;
        }

        Node<T> newNode = new Node<>(newValue);
        newNode.next = current.next;
        current.next = newNode;

        if (current == tail) {
            tail = newNode;
        }
    }

 
    public void deleteFromHead() {
        if (head == null) {
            System.out.println("List empty hai");
            return;
        }

        if (head == tail) {
            head = null;
            tail = null;
            return;
        }

        head = head.next;
        tail.next = head;
    }


    public void deleteFromTail() {
        if (tail == null) {
            System.out.println("List empty hai");
            return;
        }

        if (head == tail) {
            head = null;
            tail = null;
            return;
        }

        Node<T> previous = head;

        while (previous.next != tail) {
            previous = previous.next;
        }

        previous.next = head;
        tail = previous;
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

        Node<T> target = nodeAtPosition(position);

        if (target == null) {
            System.out.println("Invalid position");
            return;
        }

        unlink(target);
    }

    public void deleteBeforeValue(T targetValue) {
        Node<T> target = findFirst(targetValue);

        if (target == null) {
            System.out.println("Target value nahi mili");
            return;
        }

        if (head == tail) {
            System.out.println("Single node ke pehle koi alag node nahi hai");
            return;
        }

        Node<T> previous = tail;

        while (previous.next != target) {
            previous = previous.next;
        }

 
        unlink(previous);
    }

    private Node<T> findFirst(T targetValue) {
        if (head == null) {
            return null;
        }

        Node<T> current = head;

        do {
            if (Objects.equals(current.data, targetValue)) {
                return current;
            }
            current = current.next;
        } while (current != head);

        return null;
    }

    private Node<T> nodeAtPosition(int position) {
        if (head == null || position < 1) {
            return null;
        }

        Node<T> current = head;

        for (int i = 1; i < position; i++) {
            current = current.next;

            if (current == head) {
                return null;
            }
        }

        return current;
    }

    private void unlink(Node<T> node) {
        if (head == tail) {
            head = null;
            tail = null;
            return;
        }

        if (node == head) {
            deleteFromHead();
            return;
        }

        Node<T> previous = head;

        while (previous.next != node) {
            previous = previous.next;
        }

        previous.next = node.next;

        if (node == tail) {
            tail = previous;
        }

        tail.next = head;
    }

    public void display() {
        if (head == null) {
            System.out.println("null");
            return;
        }

        Node<T> current = head;

        do {
            System.out.print(current.data + " -> ");
            current = current.next;
        } while (current != head);

        System.out.println("(back to head)");
    }

    public static void main(String[] args) {
        GCircularSinglyLinkedList<Integer> list = new GCircularSinglyLinkedList<>();

        System.out.println("===== CIRCULAR SINGLY LINKED LIST DEMO =====");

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
        GCircularSinglyLinkedList<String> names = new GCircularSinglyLinkedList<>();
        names.insertAtHead("Aman");
        names.insertAtTail("Ravi");
        names.insertAfterValue("Aman", "Neha");
        names.display();
    }
}
