import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;
import java.util.concurrent.Semaphore;


public class CalculatorImplementation extends UnicastRemoteObject implements Calculator{

    private final Stack<Integer> stack;
    private final Semaphore semaphore;
    CalculatorImplementation() throws RemoteException {
        super();
        this.stack = new Stack<>();
        this.semaphore = new Semaphore(1);
    }

    @Override
    public void pushValue(int value) throws RemoteException {
        try {
            semaphore.acquire();
            stack.push(value);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            semaphore.release();
        }
    }

    @Override
    public void pushOperation(String operator) throws RemoteException, NoSuchMethodException {
        try {
            if (this.stack.isEmpty()) {
                throw new IllegalStateException("Cannot perform operation on empty stack");
            }
            semaphore.acquire();
            List<Integer> numberList = new ArrayList<>();
            while (!this.stack.isEmpty()) {
                numberList.add(this.stack.pop());
            }
            if (numberList.isEmpty()) {
                throw new IllegalStateException("Stack was empty while collecting numbers");
            }
            int result = 0;
            switch (operator) {
                case "max":
                    result = this.max(numberList);
                    break;
                case "min":
                    result = this.min(numberList);
                    break;
                case "lcm":
                    result = this.lcm(numberList);
                    break;
                case "gcd":
                    result = this.gcd(numberList);
                    break;
                default:
                    break;
            }
            stack.push(result);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            semaphore.release();
        }
    }

    @Override
    public int pop() throws RemoteException {
        try {
            semaphore.acquire();
            if (stack.isEmpty()){
                return -1;
            }
            return stack.pop();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return -1; // indicate error
        } finally {
            semaphore.release();
        }
    }

    @Override
    public boolean isEmpty() throws RemoteException {
        try {
            semaphore.acquire();
            return stack.isEmpty();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return true;
        } finally {
            semaphore.release();
        }
    }

    @Override
    public int delayPop(int millis) throws RemoteException, InterruptedException {
        try {
            semaphore.acquire();
            Thread.sleep(millis);
            if (stack.isEmpty()) {
                throw new IllegalStateException("Cannot delayPop from empty stack");
            }
            return this.stack.pop();
        } finally {
            semaphore.release();
        }
    }

    private int max(List<Integer> list){
        return Collections.max(list);
    }

    private int min(List<Integer> list){
        return Collections.min(list);
    }

    private int lcm(List<Integer> numberList){
        int result = numberList.get(0);
        for (int i = 1; i < numberList.size(); i++) {
            result = lcm_helper(result, numberList.get(i));
        }
        return result;
    }

    private int gcd(List<Integer> numberList){
        int result = numberList.get(0);
        for (int i = 1; i < numberList.size(); i++) {
            result = gcd_helper(result, numberList.get(i));
        }
        return result;
    }

    private int lcm_helper(int a, int b) {
        return Math.abs(a * b) / gcd(a, b);
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    private int gcd_helper(int a, int b){
        if(b == 0){
            return a;
        }
        else {
            return gcd(b, a % b);
        }
    }

}
