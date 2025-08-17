import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;
public class CalculatorMultiClientTest {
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
    void testAllOperationsConcurrently() throws Exception {
        String[] operations = {"max", "min", "gcd", "lcm"};
        CountDownLatch latch = new CountDownLatch(operations.length);
        ConcurrentLinkedQueue<Integer> results = new ConcurrentLinkedQueue<>();

        for (int i = 0; i < operations.length; i++) {
            final int val1 =  5;
            final int val2 = 10;
            final String operation = operations[i];

            new Thread(() -> {
                try {
                    calculator.pushValue(val1);
                    calculator.pushValue(val2);
                    calculator.pushOperation(operation);
                    results.add(calculator.pop());
                } catch (Exception e) {
                    e.printStackTrace();
                } finally {
                    latch.countDown();
                }
            }).start();
        }

        latch.await();

        //  assert that all expected results exist somewhere
        int[] expectedResults = {5, 5, 10, 10}; // min, gcd, max, lcm
        for (int val : expectedResults) {
            assertTrue(results.contains(val), "Expected value missing: " + val);
        }

        // stack should be empty
        assertTrue(calculator.isEmpty());
    }
    @Test
    void testPushValueConcurrently() throws Exception {
        int threads = 4;
        CountDownLatch latch = new CountDownLatch(threads);
        ConcurrentLinkedQueue<Integer> results = new ConcurrentLinkedQueue<>();

        for (int i = 1; i <= threads; i++) {
            final int val = i * 10;
            new Thread(() -> {
                try {
                    calculator.pushValue(val);
                    results.add(calculator.pop());
                } catch (Exception e) {
                    e.printStackTrace();
                } finally {
                    latch.countDown();
                }
            }).start();
        }

        latch.await();

        for (int i = 1; i <= threads; i++) {
            assertTrue(results.contains(i * 10), "Expected pushValue result missing: " + (i * 10));
        }

        assertTrue(calculator.isEmpty());
    }

    @Test
    void testDelayPopConcurrently() throws Exception {
        int threads = 3;
        CountDownLatch latch = new CountDownLatch(threads);
        ConcurrentLinkedQueue<Integer> results = new ConcurrentLinkedQueue<>();

        for (int i = 1; i <= threads; i++) {
            final int val = i * 5;
            calculator.pushValue(val);
            new Thread(() -> {
                try {
                    int popped = calculator.delayPop(100); // 100ms delay
                    results.add(popped);
                } catch (Exception e) {
                    e.printStackTrace();
                } finally {
                    latch.countDown();
                }
            }).start();
        }

        latch.await();

        for (int i = 1; i <= threads; i++) {
            assertTrue(results.contains(i * 5), "Expected delayPop result missing: " + (i * 5));
        }

        assertTrue(calculator.isEmpty());
    }

    @Test
    void testIsEmptyConcurrently() throws Exception {
        int threads = 4;
        CountDownLatch latch = new CountDownLatch(threads);
        ConcurrentLinkedQueue<Boolean> results = new ConcurrentLinkedQueue<>();

        calculator.pushValue(1); // stack is not empty initially

        for (int i = 0; i < threads; i++) {
            new Thread(() -> {
                try {
                    results.add(calculator.isEmpty());
                } catch (Exception e) {
                    e.printStackTrace();
                } finally {
                    latch.countDown();
                }
            }).start();
        }

        latch.await();

        // all threads should see stack as not empty
        for (Boolean isEmpty : results) {
            assertFalse(isEmpty, "Stack should not be empty yet");
        }

        // clean up stack
        calculator.pop();
        assertTrue(calculator.isEmpty());
    }
}
