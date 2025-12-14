package chatbot;

public class Chatbot {

    public static String reply(String userInput) {
        String processed = NLPProcessor.process(userInput);
        return KnowledgeBase.getResponse(processed);
    }
}
