import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class ChatbotServer {
    public static void main(String[] args) {
        try {
            int port = 1099;
            LocateRegistry.createRegistry(port);
            ChatbotImpl chatbot = new ChatbotImpl();
            String serviceName = "ChatbotService";
            Naming.rebind("rmi://localhost:" + port + "/" + serviceName, chatbot);
            System.out.println("Chatbot Server is ready and waiting for client requests...");
        } catch (Exception e) {
            System.err.println("Server exception: " + e.toString());
            e.printStackTrace();
        }
    }
}