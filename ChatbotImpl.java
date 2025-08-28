import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import java.util.Arrays;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class ChatbotImpl extends UnicastRemoteObject implements Chatbot {

    // Use a thread-safe map to store history for each client session.
    private final Map<String, List<String>> sessionHistories = new ConcurrentHashMap<>();

    // A list of jokes for the new feature.
    private final List<String> jokes = Arrays.asList(
            "Why don't scientists trust atoms? Because they make up everything!",
            "I told my wife she was drawing her eyebrows too high. She looked surprised.",
            "Why did the scarecrow win an award? Because he was outstanding in his field!",
            "What do you call a fake noodle? An Impasta!");
    private final Random random = new Random();

    protected ChatbotImpl() throws RemoteException {
        super();
    }

    @Override
    public String sendMessage(String sessionId, String clientMessage) throws RemoteException {
        List<String> history = sessionHistories.get(sessionId);
        if (history == null) {
            throw new RemoteException("Invalid or expired session ID: " + sessionId);
        }

        String logMessage = String.format("[%s] Client: %s",
                LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss")), clientMessage);
        history.add(logMessage);
        System.out.printf("Session [%s] Received: %s\n", sessionId.substring(0, 8), clientMessage);

        String response = generateResponse(clientMessage);
        // Also log the bot's response to the history for a complete conversation log.
        String botLogMessage = String.format("[%s] Bot: %s",
                LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss")), response);
        history.add(botLogMessage);

        return response;
    }

    private String generateResponse(String message) {
        String lowerCaseMessage = message.toLowerCase();
        if (lowerCaseMessage.contains("hello") || lowerCaseMessage.contains("hi")) {
            return "Hello there! How can I help you today?";
        } else if (lowerCaseMessage.contains("how are you")) {
            return "I'm just a bunch of code, but I'm doing great! Thanks for asking.";
        } else if (lowerCaseMessage.contains("time")) {
            return "The current time is " + LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        } else if (lowerCaseMessage.contains("joke")) {
            try {
                return tellJoke();
            } catch (RemoteException e) {
                return "I wanted to tell you a joke, but my humor module is offline.";
            }
        } else {
            return "I'm not sure how to respond to that. Try asking me for the time, a joke, or say hello!";
        }
    }

    @Override
    public String tellJoke() throws RemoteException {
        // Select and return a random joke from the list.
        System.out.println("Server received request for a joke.");
        return jokes.get(random.nextInt(jokes.size()));
    }

    @Override
    public List<String> getHistory(String sessionId) throws RemoteException {
        List<String> history = sessionHistories.get(sessionId);
        if (history == null) {
            // Return empty list for invalid session to avoid client errors
            return new ArrayList<>();
        }
        System.out.printf("Server sending history for session [%s].\n", sessionId.substring(0, 8));
        // Return a copy to prevent modification issues
        return new ArrayList<>(history);
    }

    @Override
    public String startSession() throws RemoteException {
        String sessionId = UUID.randomUUID().toString();
        // We can use a simple ArrayList here because we will access it via the
        // thread-safe ConcurrentHashMap. The list itself must also be thread-safe.
        sessionHistories.put(sessionId, Collections.synchronizedList(new ArrayList<>()));
        System.out.printf("New session started: [%s]\n", sessionId.substring(0, 8));
        return sessionId;
    }

    @Override
    public void endSession(String sessionId) throws RemoteException {
        if (sessionId != null) {
            sessionHistories.remove(sessionId);
            System.out.printf("Session ended: [%s]\n", sessionId.substring(0, 8));
        }
    }
}