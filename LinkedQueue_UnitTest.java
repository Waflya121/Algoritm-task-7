import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class LinkedQueueTest {

    private LinkedQueue queue;

    @BeforeEach
    public void setUp() {
        queue = new LinkedQueue();
    }

    @Test
    public void testNewQueueIsEmpty() {
        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());
    }

    @Test
    public void testFifoOrder() {
        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);

        assertEquals(1, queue.dequeue());
        assertEquals(2, queue.dequeue());
        assertEquals(3, queue.dequeue());
        assertTrue(queue.isEmpty());
    }

    @Test
    public void testPeekDoesNotRemove() {
        queue.enqueue(10);
        queue.enqueue(20);

        assertEquals(10, queue.peek());
        assertEquals(2, queue.size());
    }

    @Test
    public void testDequeueOnEmptyThrows() {
        assertThrows(IllegalStateException.class, () -> queue.dequeue());
    }

    @Test
    public void testPeekOnEmptyThrows() {
        assertThrows(IllegalStateException.class, () -> queue.peek());
    }

    @Test
    public void testRotateByZero() {
        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);
        queue.rotate(0);
        assertArrayEquals(new int[]{1, 2, 3}, queue.toArray());
    }

    @Test
    public void testRotateByK() {
        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);
        queue.enqueue(4);
        queue.enqueue(5);
        queue.rotate(2);
        assertArrayEquals(new int[]{3, 4, 5, 1, 2}, queue.toArray());
    }

    @Test
    public void testRotateBySize() {
        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);
        queue.rotate(3);
        assertArrayEquals(new int[]{1, 2, 3}, queue.toArray());
    }

    @Test
    public void testRotateByMoreThanSize() {
        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);
        queue.rotate(5);
        assertArrayEquals(new int[]{3, 1, 2}, queue.toArray());
    }

    @Test
    public void testRotateEmptyQueue() {
        queue.rotate(3);
        assertTrue(queue.isEmpty());
    }

    @Test
    public void testRotateSingleElement() {
        queue.enqueue(42);
        queue.rotate(1);
        assertArrayEquals(new int[]{42}, queue.toArray());
    }

    @Test
    public void testSizeAfterManyOperations() {
        int n = 1000;
        for (int i = 0; i < n; i++) {
            queue.enqueue(i);
        }
        assertEquals(n, queue.size());

        for (int i = 0; i < n; i++) {
            assertEquals(i, queue.dequeue());
        }
        assertTrue(queue.isEmpty());
    }
}
