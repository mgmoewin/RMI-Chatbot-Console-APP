
// Source code is decompiled from a .class file using FernFlower decompiler.
import java.io.PrintStream;
import java.rmi.Naming;
import java.rmi.RemoteException;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

public class Client {
    public Client() {
    }

    private static double readDouble(Scanner var0, String var1) {
        while (true) {
            System.out.print(var1);

            try {
                return var0.nextDouble();
            } catch (InputMismatchException var3) {
                System.err.println("Invalid input. Please enter a valid number.");
                var0.next();
            }
        }
    }

    public static void main(String[] var0) {
        try {
            Scanner var1 = new Scanner(System.in);

            try {
                Calculator var2 = (Calculator) Naming.lookup("rmi://localhost:1099/CalculatorService");
                System.out.println("Client connected to Calculator Service.");

                label77: while (true) {
                    while (true) {
                        System.out.print(
                                "\nEnter operation (+, -, *, /, 'h' for history, 'c' to clear, or 'q' to quit): ");
                        String var3 = var1.next();
                        if (var3.equalsIgnoreCase("q")) {
                            System.out.println("Client shutting down.");
                            break label77;
                        }

                        if (var3.equalsIgnoreCase("h")) {
                            try {
                                List<String> var19 = var2.getHistory();
                                System.out.println("\n--- Calculation History ---");
                                if (var19.isEmpty()) {
                                    System.out.println("No calculations have been performed yet.");
                                } else {
                                    PrintStream var10001 = System.out;
                                    Objects.requireNonNull(var10001);
                                    var19.forEach(var10001::println);
                                }

                                System.out.println("---------------------------");
                            } catch (RemoteException var15) {
                                System.err.println("Error fetching history from server: " + var15.getMessage());
                            }
                        } else if (var3.equalsIgnoreCase("c")) {
                            try {
                                var2.clearHistory();
                                System.out.println("Server calculation history has been cleared.");
                            } catch (RemoteException var14) {
                                System.err.println("Error clearing history on server: " + var14.getMessage());
                            }
                        } else if (var3.length() == 1 && "+-*/".contains(var3)) {
                            char var4 = var3.charAt(0);
                            double var5 = readDouble(var1, "Enter the first number: ");
                            double var7 = readDouble(var1, "Enter the second number: ");

                            try {
                                double var9;
                                String var11;
                                switch (var4) {
                                    case '*':
                                        var9 = var2.multiply(var5, var7);
                                        var11 = "*";
                                        break;
                                    case '+':
                                        var9 = var2.add(var5, var7);
                                        var11 = "+";
                                        break;
                                    case ',':
                                    case '.':
                                    default:
                                        System.err.println("Internal error: Unhandled operation.");
                                        continue;
                                    case '-':
                                        var9 = var2.subtract(var5, var7);
                                        var11 = "-";
                                        break;
                                    case '/':
                                        var9 = var2.divide(var5, var7);
                                        var11 = "/";
                                }

                                System.out.println("Result of " + var5 + " " + var11 + " " + var7 + " is: " + var9);
                            } catch (RemoteException var16) {
                                System.err.println("Error from server: " + var16.getMessage());
                            }
                        } else {
                            System.err.println("Invalid operation. Please try again.");
                        }
                    }
                }
            } catch (Throwable var17) {
                try {
                    var1.close();
                } catch (Throwable var13) {
                    var17.addSuppressed(var13);
                }

                throw var17;
            }

            var1.close();
        } catch (Exception var18) {
            System.err.println("Client exception: " + var18.toString());
            var18.printStackTrace();
        }

    }
}
