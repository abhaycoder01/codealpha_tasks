import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;

public class StudentGradeTrackerPro extends JFrame {

    private JTextField nameField, marksField, searchField;
    private JTable table;
    private DefaultTableModel model;
    private JLabel totalLabel, avgLabel, highLabel, lowLabel;
    private int studentId = 1;

    public StudentGradeTrackerPro() {
        setTitle("Student Grade Tracker - Pro");
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel main = new JPanel(new BorderLayout(10,10));
        main.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        JLabel title = new JLabel("STUDENT GRADE TRACKER", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(new Color(33, 102, 172));
        add(title, BorderLayout.NORTH);

        JPanel top = new JPanel(new GridLayout(2,1,10,10));

        JPanel input = new JPanel(new FlowLayout(FlowLayout.LEFT));
        input.add(new JLabel("Name:"));
        nameField = new JTextField(15);
        input.add(nameField);

        input.add(new JLabel("Marks:"));
        marksField = new JTextField(8);
        input.add(marksField);

        JButton addBtn = new JButton("Add Student");
        JButton deleteBtn = new JButton("Delete");
        JButton clearBtn = new JButton("Clear All");
        JButton saveBtn = new JButton("Save CSV");

        input.add(addBtn);
        input.add(deleteBtn);
        input.add(clearBtn);
        input.add(saveBtn);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.add(new JLabel("Search Name:"));
        searchField = new JTextField(15);
        JButton searchBtn = new JButton("Search");
        searchPanel.add(searchField);
        searchPanel.add(searchBtn);

        top.add(input);
        top.add(searchPanel);

        main.add(top, BorderLayout.NORTH);

        model = new DefaultTableModel(
                new String[]{"ID","Name","Marks","Grade","Status"},0);

        table = new JTable(model);
        table.setRowHeight(25);
        main.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel stats = new JPanel(new GridLayout(1,4,10,10));
        totalLabel = createCard("Total: 0");
        avgLabel = createCard("Average: 0");
        highLabel = createCard("Highest: 0");
        lowLabel = createCard("Lowest: 0");

        stats.add(totalLabel);
        stats.add(avgLabel);
        stats.add(highLabel);
        stats.add(lowLabel);

        main.add(stats, BorderLayout.SOUTH);
        add(main, BorderLayout.CENTER);

        addBtn.addActionListener(e -> addStudent());

        deleteBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                model.removeRow(row);
                updateStats();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Select a student first.");
            }
        });

        clearBtn.addActionListener(e -> {
            model.setRowCount(0);
            studentId = 1;
            updateStats();
        });

        saveBtn.addActionListener(e -> saveCSV());

        searchBtn.addActionListener(e -> searchStudent());
    }

    private JLabel createCard(String text) {
        JLabel label = new JLabel(text, JLabel.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 18));
        label.setOpaque(true);
        label.setBackground(new Color(230, 240, 255));
        label.setBorder(BorderFactory.createLineBorder(
                new Color(100, 149, 237), 2));
        return label;
    }

    private void addStudent() {
        String name = nameField.getText().trim();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Enter student name.");
            return;
        }

        try {
            double marks = Double.parseDouble(marksField.getText());

            String grade = getGrade(marks);
            String status = marks >= 40 ? "Pass" : "Fail";

            model.addRow(new Object[]{
                    studentId++, name, marks, grade, status
            });

            nameField.setText("");
            marksField.setText("");

            updateStats();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Enter valid marks.");
        }
    }

    private String getGrade(double marks) {
        if (marks >= 90) return "A";
        if (marks >= 80) return "B";
        if (marks >= 70) return "C";
        if (marks >= 60) return "D";
        return "F";
    }

    private void updateStats() {
        int rows = model.getRowCount();

        if (rows == 0) {
            totalLabel.setText("Total: 0");
            avgLabel.setText("Average: 0");
            highLabel.setText("Highest: 0");
            lowLabel.setText("Lowest: 0");
            return;
        }

        double total = 0;
        double highest = Double.MIN_VALUE;
        double lowest = Double.MAX_VALUE;

        for (int i = 0; i < rows; i++) {
            double marks = Double.parseDouble(
                    model.getValueAt(i, 2).toString());

            total += marks;
            highest = Math.max(highest, marks);
            lowest = Math.min(lowest, marks);
        }

        totalLabel.setText("Total: " + rows);
        avgLabel.setText(String.format("Average: %.2f", total / rows));
        highLabel.setText(String.format("Highest: %.2f", highest));
        lowLabel.setText(String.format("Lowest: %.2f", lowest));
    }

    private void searchStudent() {
        String key = searchField.getText().trim().toLowerCase();

        for (int i = 0; i < model.getRowCount(); i++) {
            String name = model.getValueAt(i,1)
                    .toString().toLowerCase();

            if (name.contains(key)) {
                table.setRowSelectionInterval(i, i);
                table.scrollRectToVisible(
                        table.getCellRect(i, 0, true));
                return;
            }
        }

        JOptionPane.showMessageDialog(this,
                "Student not found.");
    }

    private void saveCSV() {
        try (PrintWriter pw = new PrintWriter(
                new FileWriter("students.csv"))) {

            pw.println("ID,Name,Marks,Grade,Status");

            for (int i = 0; i < model.getRowCount(); i++) {
                pw.println(
                        model.getValueAt(i,0) + "," +
                        model.getValueAt(i,1) + "," +
                        model.getValueAt(i,2) + "," +
                        model.getValueAt(i,3) + "," +
                        model.getValueAt(i,4)
                );
            }

            JOptionPane.showMessageDialog(this,
                    "Saved to students.csv");

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this,
                    "Error saving file.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
                new StudentGradeTrackerPro().setVisible(true));
    }
}