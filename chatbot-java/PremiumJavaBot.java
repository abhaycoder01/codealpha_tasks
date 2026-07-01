import java.awt.*;
import java.io.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashMap;
import javax.swing.*;

public class PremiumJavaBot extends JFrame {

    private JTextArea chatArea;
    private JTextField inputField;
    private HashMap<String, String> knowledge = new HashMap<>();

    public PremiumJavaBot() {

        loadKnowledge();

        setTitle("🤖 JavaBot AI Assistant");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel header = new JPanel();
        header.setBackground(new Color(30, 41, 59));

        JLabel title = new JLabel("🤖 JavaBot AI Assistant");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 24));

        header.add(title);
        add(header, BorderLayout.NORTH);

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        chatArea.setBackground(new Color(15, 23, 42));
        chatArea.setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(chatArea);
        add(scrollPane, BorderLayout.CENTER);

        JPanel quickPanel = new JPanel();

        JButton helloBtn = new JButton("Hello");
        JButton javaBtn = new JButton("Java");
        JButton aiBtn = new JButton("AI");
        JButton jokeBtn = new JButton("Joke");

        quickPanel.add(helloBtn);
        quickPanel.add(javaBtn);
        quickPanel.add(aiBtn);
        quickPanel.add(jokeBtn);

        JPanel bottom = new JPanel(new BorderLayout());

        inputField = new JTextField();

        JButton sendBtn = new JButton("Send");
        JButton clearBtn = new JButton("Clear");
        JButton saveBtn = new JButton("Save Chat");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(sendBtn);
        buttonPanel.add(clearBtn);
        buttonPanel.add(saveBtn);

        bottom.add(inputField, BorderLayout.CENTER);
        bottom.add(buttonPanel, BorderLayout.EAST);

        JPanel south = new JPanel(new BorderLayout());
        south.add(quickPanel, BorderLayout.NORTH);
        south.add(bottom, BorderLayout.SOUTH);

        add(south, BorderLayout.SOUTH);

        botReply("Hello! I am JavaBot AI Assistant.");
        botReply("Ask me about Java, AI, date, time or programming.");

        sendBtn.addActionListener(e -> sendMessage());
        inputField.addActionListener(e -> sendMessage());

        clearBtn.addActionListener(e -> {
            chatArea.setText("");
            botReply("Chat cleared.");
        });

        saveBtn.addActionListener(e -> saveChat());

        helloBtn.addActionListener(e -> process("hello"));
        javaBtn.addActionListener(e -> process("what is java"));
        aiBtn.addActionListener(e -> process("what is ai"));
        jokeBtn.addActionListener(e -> process("tell me a joke"));
    }

    private void loadKnowledge() {

        knowledge.put("hello",
                "Hello! How can I help you?");
        knowledge.put("hi",
                "Hello! How can I help you?");
        knowledge.put("how are you",
                "I am doing great.");

        knowledge.put("what is ai",
                "Artificial Intelligence is the simulation of human intelligence by machines.");

        knowledge.put("how ai works",
                "AI works using data, algorithms and machine learning.");

        knowledge.put("what is java",
                "Java is a high-level object-oriented programming language.");

        knowledge.put("what is machine learning",
                "Machine Learning is a branch of AI that enables computers to learn from data.");

        knowledge.put("what is deep learning",
                "Deep Learning uses neural networks.");

        knowledge.put("what is oops",
                "OOP stands for Object-Oriented Programming.");

        knowledge.put("what is inheritance",
                "Inheritance allows one class to acquire properties of another.");

        knowledge.put("what is polymorphism",
                "Polymorphism means one thing having many forms.");

        knowledge.put("what is encapsulation",
                "Encapsulation means wrapping data and methods together.");

        knowledge.put("tell me a joke",
                "Why do programmers prefer dark mode? Because light attracts bugs!");

        knowledge.put("who created you",
                "I was created by Abhay Kumar Singh.");

        knowledge.put("bye",
                "Goodbye! Have a nice day.");

        knowledge.put("thank you",
                "You're welcome!");
    }

    private void sendMessage() {
        String msg = inputField.getText().trim();

        if (!msg.isEmpty()) {
            process(msg);
            inputField.setText("");
        }
    }

    private void process(String msg) {
        chatArea.append("🧑 You: " + msg + "\n");
        chatArea.append("🤖 Bot: "
                + getResponse(msg.toLowerCase()) + "\n\n");
    }

    private void botReply(String msg) {
        chatArea.append("🤖 Bot: " + msg + "\n\n");
    }

    private String getResponse(String message) {

        if (message.equals("date"))
            return "Today's date is "
                    + LocalDate.now();

        if (message.equals("time"))
            return "Current time is "
                    + LocalTime.now().withNano(0);

        if (knowledge.containsKey(message))
            return knowledge.get(message);

        return "Sorry, I don't know the answer to that question.";
    }

    private void saveChat() {

        try (PrintWriter pw =
                     new PrintWriter(
                             new FileWriter(
                                     "chat_history.txt"))) {

            pw.print(chatArea.getText());

            JOptionPane.showMessageDialog(
                    this,
                    "Chat saved successfully.");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error saving file.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
                new PremiumJavaBot().setVisible(true));
    }
}