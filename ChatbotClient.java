import java.rmi.Naming;
import java.util.Scanner;
import java.util.List;

public class ChatbotClient {
    public static void main(String[] args) {
        String sessionId = null;
        Chatbot chatbot = null;
        try {
            int port = 1099;
            String serviceName = "ChatbotService";
            chatbot = (Chatbot) Naming.lookup("rmi://localhost:" + port + "/" + serviceName);

            // Start a new session with the server
            sessionId = chatbot.startSession();
            System.out.println(
                    "Client connected. Type 'history' for your log, 'joke' for a random joke, or 'quit' to exit.");
            System.out.println("Bot: Hello! How can I assist you?");

            try (Scanner scanner = new Scanner(System.in)) {
                String userInput;
                do {
                    System.out.print("You: ");
                    userInput = scanner.nextLine();

                    if (userInput.equalsIgnoreCase("history")) {
                        List<String> history = chatbot.getHistory(sessionId);
                        System.out.println("\n--- Your Conversation History ---");
                        if (history.isEmpty()) {
                            System.out.println("No messages yet.");
                        } else {
                            history.forEach(System.out::println);
                        }
                        System.out.println("---------------------------------");
                    } else if (userInput.equalsIgnoreCase("joke")) {
                        String joke = chatbot.tellJoke();
                        System.out.println("Bot: " + joke);
                    } else if (!userInput.equalsIgnoreCase("quit")) {
                        String response = chatbot.sendMessage(sessionId, userInput);
                        System.out.println("Bot: " + response);
                    }
                } while (!userInput.equalsIgnoreCase("quit"));
            }
            System.out.println("Client shutting down.");
        } catch (Exception e) {
            System.err.println("Client exception: " + e.toString());
            e.printStackTrace();
        } finally {
            if (sessionId != null && chatbot != null) {
                try {
                    // Clean up the session on the server
                    chatbot.endSession(sessionId);
                } catch (Exception e) {
                    System.err.println("Error while ending session: " + e.getMessage());
                }
            }
        }
    }
}