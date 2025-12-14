package chatbot;

import java.awt.*;
import javax.swing.*;

public class ChatbotGUI {

    public static void main(String[] args) {

        JFrame frame = new JFrame("AI Chatbot");
        frame.setSize(400, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextArea chatArea = new JTextArea();
        chatArea.setEditable(false);

        JTextField inputField = new JTextField();
        JButton sendButton = new JButton("Send");

        JScrollPane scroll = new JScrollPane(chatArea);

        sendButton.addActionListener(e -> {
            String userText = inputField.getText();
            chatArea.append("You: " + userText + "\n");

            String botReply = Chatbot.reply(userText);
            chatArea.append("Bot: " + botReply + "\n\n");

            inputField.setText("");
        });

        frame.setLayout(new BorderLayout());
        frame.add(scroll, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(inputField, BorderLayout.CENTER);
        bottomPanel.add(sendButton, BorderLayout.EAST);

        frame.add(bottomPanel, BorderLayout.SOUTH);
        frame.setVisible(true);
    }
}
