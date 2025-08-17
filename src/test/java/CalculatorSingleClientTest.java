import org.junit.jupiter.api.*;
import java.util.concurrent.CountDownLatch;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorSingleClientTest {

    private static CalculatorImplementation calculator;

    @BeforeAll
    static void setup() throws Exception {
        calculator = new CalculatorImplementation();
    }

    @BeforeEach
    void resetStack() throws Exception {
        while (!calculator.isEmpty()) {
            calculator.pop();
        }
    }

    @Test
    void testPushPop() throws Exception {
        calculator.pushValue(10);
        calculator.pushValue(20);
        assertEquals(20, calculator.pop());
        assertEquals(10, calculator.pop());
        assertTrue(calculator.isEmpty());
    }

    @Test
    void testPushOperationMax() throws Exception {
        calculator.pushValue(5);
        calculator.pushValue(15);
        calculator.pushOperation("max");
        assertEquals(15, calculator.pop());
    }

    @Test
    void testPushOperationMin() throws Exception {
        calculator.pushValue(2);
        calculator.pushValue(7);
        calculator.pushOperation("min");
        assertEquals(2, calculator.pop());
    }

    @Test
    void testDelayPop() throws Exception {
        calculator.pushValue(42);
        long start = System.currentTimeMillis();
        int value = calculator.delayPop(500);
        long elapsed = System.currentTimeMillis() - start;
        assertTrue(elapsed >= 500);
        assertEquals(42, value);
    }

    @Test
    void testGcdLcmOperations() throws Exception {

        calculator.pushValue(4);
        calculator.pushValue(6);
        calculator.pushOperation("lcm");
        assertEquals(12, calculator.pop());
    }

    @Test
    void testLcmOperations() throws Exception {
        calculator.pushValue(4);
        calculator.pushValue(6);
        calculator.pushOperation("lcm");
        assertEquals(12, calculator.pop());
    }

    @Test
    void testPopDirectly() throws Exception {
        calculator.pushValue(100);
        calculator.pushValue(200);

        int firstPop = calculator.pop();
        assertEquals(200, firstPop);

        int secondPop = calculator.pop();
        assertEquals(100, secondPop);

        assertTrue(calculator.isEmpty());
    }
}
