import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class LinkedBracketStackTest {

    private LinkedBracketStack stack;

    @BeforeEach
    public void setUp() {
        stack = new LinkedBracketStack();
    }

    @Test
    public void testNewStackIsEmpty() {
        assertTrue(stack.isEmpty());
        assertEquals(0, stack.size());
    }

    @Test
    public void testPushIncreasesSize() {
        stack.push('(');
        assertFalse(stack.isEmpty());
        assertEquals(1, stack.size());
        stack.push('[');
        assertEquals(2, stack.size());
        stack.push('{');
        assertEquals(3, stack.size());
    }

    @Test
    public void testLifoOrder() {
        stack.push('(');
        stack.push('[');
        stack.push('{');

        assertEquals('{', stack.pop());
        assertEquals('[', stack.pop());
        assertEquals('(', stack.pop());
        assertTrue(stack.isEmpty());
    }

    @Test
    public void testTopDoesNotRemove() {
        stack.push('(');
        stack.push('[');

        assertEquals('[', stack.top());
        assertEquals(2, stack.size());
        assertEquals('[', stack.top());
        assertEquals(2, stack.size());
    }

    @Test
    public void testPopOnEmptyThrows() {
        assertThrows(IllegalStateException.class, () -> stack.pop());
    }

    @Test
    public void testTopOnEmptyThrows() {
        assertThrows(IllegalStateException.class, () -> stack.top());
    }

    @Test
    public void testPopAfterAllRemovedThrows() {
        stack.push('(');
        assertEquals('(', stack.pop());
        assertTrue(stack.isEmpty());
        assertThrows(IllegalStateException.class, () -> stack.pop());
    }

    @Test
    public void testPushInvalidCharacterThrows() {
        assertThrows(IllegalArgumentException.class, () -> stack.push('a'));
        assertThrows(IllegalArgumentException.class, () -> stack.push('1'));
        assertThrows(IllegalArgumentException.class, () -> stack.push(' '));
        assertTrue(stack.isEmpty());
    }

    @Test
    public void testAllBracketTypes() {
        char[] brackets = {'(', ')', '[', ']', '{', '}'};
        for (char c : brackets) {
            stack.push(c);
        }
        assertEquals(6, stack.size());
        for (int i = brackets.length - 1; i >= 0; i--) {
            assertEquals(brackets[i], stack.pop());
        }
        assertTrue(stack.isEmpty());
    }

    @Test
    public void testManyElementsBoundaries() {
        int n = 1000;
        for (int i = 0; i < n; i++) {
            stack.push(i % 2 == 0 ? '(' : ')');
        }
        assertEquals(n, stack.size());

        assertEquals(')', stack.top());

        for (int i = 0; i < n; i++) {
            stack.pop();
        }
        assertTrue(stack.isEmpty());
        assertThrows(IllegalStateException.class, () -> stack.top());
    }

    @Test
    public void testDuplicateValuesAllowed() {
        stack.push('(');
        stack.push('(');
        stack.push('(');
        assertEquals(3, stack.size());
        assertEquals('(', stack.pop());
        assertEquals('(', stack.pop());
        assertEquals('(', stack.pop());
        assertTrue(stack.isEmpty());
    }
}
