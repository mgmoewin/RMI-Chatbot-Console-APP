
// Source code is decompiled from a .class file using FernFlower decompiler.
import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class Server {
    public Server() {
    }

    public static void main(String[] var0) {
        try {
            LocateRegistry.createRegistry(1099);
            CalculatorImpl var1 = new CalculatorImpl();
            Naming.rebind("rmi://localhost:1099/CalculatorService", var1);
            System.out.println("Calculator Server is ready and waiting for client requests...");
        } catch (Exception var2) {
            System.err.println("Server exception: " + var2.toString());
            var2.printStackTrace();
        }

    }
}
