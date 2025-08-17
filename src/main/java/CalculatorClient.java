import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class CalculatorClient {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            final Calculator server = (Calculator) registry.lookup("Calculator");

            System.out.println("Single Client - Max Operation");

            String resultSingle = "Empty Stack";
            server.pushValue(20);
            server.pushValue(500);
            server.pushOperation("max");
            int popValueSingle = server.pop();
            if (popValueSingle != -1) {
                resultSingle = popValueSingle + "";
            }
            System.out.println("Single Client Max Result: " + resultSingle);
            // Create multiple client threads
            System.out.println("================");
            System.out.println("");
            System.out.println("Multiple Client");

            Runnable clientTaskMax = () -> {
                try {
                    String result = "empty stack";
                    server.pushValue(12);
                    server.pushValue(18);
                    server.pushOperation("max");
                    int popValue = server.pop();
                    if (popValue != -1) {
                        result = popValue + "";
                    }
                    System.out.println("Thread-Max result: " + result);

                } catch (Exception e) {
                    e.printStackTrace();
                }
            };

            Runnable clientTaskMin = () -> {
                try {
                    String result = "empty stack";
                    server.pushValue(15);
                    server.pushValue(20);
                    server.pushOperation("min");
                    int popValue = server.pop();
                    if (popValue != -1) {
                        result = popValue + "";
                    }
                    System.out.println("Thread-Min result: " + result);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            };

            Runnable clientTaskGCD = () -> {
                try {
                    String result = "empty stack";
                    server.pushValue(7);
                    server.pushValue(5);
                    server.pushOperation("gcd");
                    int popValue = server.pop();
                    if (popValue != -1) {
                        result = popValue + "";
                    }
                    System.out.println("Thread-GCD result: " + result);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            };

            Runnable clientTaskLCM = () -> {
                try {
                    String result = "empty stack";
                    server.pushValue(7);
                    server.pushValue(15);
                    server.pushValue(3);
                    server.pushOperation("lcm");
                    int popValue = server.pop();
                    if (popValue != -1) {
                        result = popValue + "";
                    }
                    System.out.println("Thread-LCM result: " + result);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            };

            // Run threads
            Thread t1 = new Thread(clientTaskMax);
            Thread t2 = new Thread(clientTaskMin);
            Thread t3 = new Thread(clientTaskGCD);
            Thread t4 = new Thread(clientTaskLCM);

            t1.start();
            t2.start();
            t3.start();
            t4.start();

            // Wait for all threads to finish
            t1.join();
            t2.join();
            t3.join();

        } catch (RemoteException | NotBoundException | InterruptedException e) {
            e.printStackTrace();
        } catch (NoSuchMethodException e) {
            throw new RuntimeException(e);
        }

    }
}