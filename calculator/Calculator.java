import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface Calculator extends Remote {
    double multiply(double var1, double var3) throws RemoteException;

    double add(double var1, double var3) throws RemoteException;

    double subtract(double var1, double var3) throws RemoteException;

    double divide(double var1, double var3) throws RemoteException;

    List<String> getHistory() throws RemoteException;

    void clearHistory() throws RemoteException;
}
