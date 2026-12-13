public class LinkedBracketStack {

    private static class Node {
        char value;
        Node next;

        Node(char value) {
            this.value = value;
        }
    }

    private Node head;
    private int count;

    public LinkedBracketStack() {
        head = null;
        count = 0;
    }

    public void push(char value) {
        if (value != '(' && value != ')' &&
            value != '[' && value != ']' &&
            value != '{' && value != '}') {
            throw new IllegalArgumentException("Only bracket characters allowed: " + value);
        }
        Node newNode = new Node(value);
        newNode.next = head;
        head = newNode;
        count++;
    }

    public char pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Cannot pop from empty stack");
        }
        char value = head.value;
        head = head.next;
        count--;
        return value;
    }

    public char top() {
        if (isEmpty()) {
            throw new IllegalStateException("Cannot read top of empty stack");
        }
        return head.value;
    }

    public int size() {
        return count;
    }

    public boolean isEmpty() {
        return head == null;
    }
}
