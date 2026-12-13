public class LinkedQueue {

    private static class Node {
        int value;
        Node next;

        Node(int value) {
            this.value = value;
        }
    }

    private Node head;
    private Node tail;
    private int count;

    public LinkedQueue() {
        head = null;
        tail = null;
        count = 0;
    }

    public void enqueue(int value) {
        Node newNode = new Node(value);
        if (tail == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        count++;
    }

    public int dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Cannot dequeue from empty queue");
        }
        int value = head.value;
        head = head.next;
        if (head == null) {
            tail = null;
        }
        count--;
        return value;
    }

    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Cannot peek empty queue");
        }
        return head.value;
    }

    public int size() {
        return count;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public void rotate(int k) {
        if (isEmpty()) return;
        int steps = k % count;
        for (int i = 0; i < steps; i++) {
            enqueue(dequeue());
        }
    }

    public int[] toArray() {
        int[] result = new int[count];
        Node current = head;
        int i = 0;
        while (current != null) {
            result[i++] = current.value;
            current = current.next;
        }
        return result;
    }
}
