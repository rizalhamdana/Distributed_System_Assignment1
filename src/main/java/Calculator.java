import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Calculator extends Remote {
    void pushValue(int value) throws RemoteException;
    void pushOperation(String operator) throws RemoteException, NoSuchMethodException;
    int pop() throws RemoteException;
    boolean isEmpty() throws RemoteException;
    int delayPop(int millis) throws RemoteException, InterruptedException;
}
