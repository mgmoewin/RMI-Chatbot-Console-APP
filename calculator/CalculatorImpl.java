
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CalculatorImpl extends UnicastRemoteObject implements Calculator {
    private final List<String> history = Collections.synchronizedList(new ArrayList<String>());

    protected CalculatorImpl() throws RemoteException {
    }

    public double multiply(double var1, double var3) throws RemoteException {
        System.out.println("Server received request to multiply " + var1 + " and " + var3);
        double var5 = var1 * var3;
        this.history.add(String.format("%.2f * %.2f = %.2f", var1, var3, var5));
        return var5;
    }

    public double add(double var1, double var3) throws RemoteException {
        System.out.println("Server received request to add " + var1 + " and " + var3);
        double var5 = var1 + var3;
        this.history.add(String.format("%.2f + %.2f = %.2f", var1, var3, var5));
        return var5;
    }

    public double subtract(double var1, double var3) throws RemoteException {
        System.out.println("Server received request to subtract " + var3 + " from " + var1);
        double var5 = var1 - var3;
        this.history.add(String.format("%.2f - %.2f = %.2f", var1, var3, var5));
        return var5;
    }

    public double divide(double var1, double var3) throws RemoteException {
        if (var3 == 0.0) {
            throw new RemoteException("Division by zero is not allowed.");
        } else {
            System.out.println("Server received request to divide " + var1 + " by " + var3);
            double var5 = var1 / var3;
            this.history.add(String.format("%.2f / %.2f = %.2f", var1, var3, var5));
            return var5;
        }
    }

    public List<String> getHistory() throws RemoteException {
        System.out.println("Server received request for calculation history.");
        return new ArrayList<String>(this.history);
    }

    public void clearHistory() throws RemoteException {
        System.out.println("Server received request to clear history.");
        this.history.clear();
    }
}
