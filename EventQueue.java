public class EventQueue {

    public static class Event {
        public final int time;
        public final int id;

        public Event(int time, int id) {
            this.time = time;
            this.id = id;
        }

        @Override
        public String toString() {
            return time + " " + id;
        }
    }

    private static class Node {
        Event event;
        Node next;

        Node(Event event) {
            this.event = event;
        }
    }

    private Node head;
    private Node tail;
    private int count;

    public EventQueue() {
        head = null;
        tail = null;
        count = 0;
    }

    public void add(int time, int id) {
        Event event = new Event(time, id);
        Node node = new Node(event);
        if (tail == null) {
            head = node;
            tail = node;
        } else {
            tail.next = node;
            tail = node;
        }
        count++;
    }

    public Event next() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        Event event = head.event;
        head = head.next;
        if (head == null) {
            tail = null;
        }
        count--;
        return event;
    }

    public Event peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        return head.event;
    }

    public int size() {
        return count;
    }

    public boolean isEmpty() {
        return count == 0;
    }
}
