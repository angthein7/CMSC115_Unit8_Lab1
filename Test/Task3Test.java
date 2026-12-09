import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class Task3Test {

    @Test
    public void testSumRange() {
        assertEquals(15, BuggyProgram.sumRange(1, 5));
    }

    @Test
    public void testSingleNumber() {
        assertEquals(5, BuggyProgram.sumRange(5, 5));
    }

    @Test
    public void testNegativeRange() {
        assertEquals(-9, BuggyProgram.sumRange(-4, -2));
    }

    @Test
    public void testRangeIncludingZero() {
        assertEquals(0, BuggyProgram.sumRange(-2, 2));
    }

    @Test
    public void testStartGreaterThanEnd() {
        assertEquals(15, BuggyProgram.sumRange(5, 1));
    }
}