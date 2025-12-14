package chatbot;

public class NLPProcessor {

    public static String process(String input) {
        input = input.toLowerCase();
        input = input.replaceAll("[^a-z ]", "");
        return input.trim();
    }
}
