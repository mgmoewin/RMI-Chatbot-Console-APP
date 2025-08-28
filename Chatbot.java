import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface Chatbot extends Remote {

    String startSession() throws RemoteException;

    String sendMessage(String sessionId, String clientMessage) throws RemoteException;

    List<String> getHistory(String sessionId) throws RemoteException;

    void endSession(String sessionId) throws RemoteException;

    String tellJoke() throws RemoteException;
}