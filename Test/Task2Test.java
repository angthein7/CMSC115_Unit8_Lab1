
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class Task2Test {

    @Test
    public void testSumEvenNumbers() {
        int[] values = {1, 2, 3, 4, 5, 6};
        assertEquals(12, BuggyProgram.sumEvenNumbers(values));
    }

    @Test
    public void testNoEvenNumbers() {
        int[] values = {1, 3, 5, 7};
        assertEquals(0, BuggyProgram.sumEvenNumbers(values));
    }

    @Test
    public void testEmptyArray() {
        int[] values = {};
        assertEquals(0, BuggyProgram.sumEvenNumbers(values));
    }

    @Test
    public void testNegativeEvenNumbers() {
        int[] values = {-2, 3, -4, 5};
        assertEquals(-6, BuggyProgram.sumEvenNumbers(values));
    }
}
