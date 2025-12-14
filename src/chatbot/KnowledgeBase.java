package chatbot;

import java.util.HashMap;

public class KnowledgeBase {

    static HashMap<String, String> data = new HashMap<>();

    static {
        data.put("hi", "Hello! How can I help you?");
        data.put("hello", "Hi there! 😊");
        data.put("your name", "I am an AI Chatbot created using Java.");
        data.put("what is ai", "AI means Artificial Intelligence.");
        data.put("who created you", "I was created by a student using Java.");
        data.put("bye", "Goodbye! Have a nice day 👋");
    }

    public static String getResponse(String input) {
        for (String key : data.keySet()) {
            if (input.contains(key)) {
                return data.get(key);
            }
        }
        return "Sorry, I didn't understand that.";
    }
}
