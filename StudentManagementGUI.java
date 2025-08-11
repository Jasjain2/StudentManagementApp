import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class StudentManagementGUI extends JFrame {
    private StudentManagementSystem sms = new StudentManagementSystem();

    private JTextField idField = new JTextField(10);
    private JTextField nameField = new JTextField(10);
    private JTextField ageField = new JTextField(10);
    private JTextArea outputArea = new JTextArea(10, 30);

    public StudentManagementGUI() {
        setTitle("Student Record Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridLayout(4, 2));

        inputPanel.add(new JLabel("ID:"));
        inputPanel.add(idField);
        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Age:"));
        inputPanel.add(ageField);

        JButton addBtn = new JButton("Add");
        JButton viewBtn = new JButton("View All");
        JButton updateBtn = new JButton("Update");
        JButton deleteBtn = new JButton("Delete");

        inputPanel.add(addBtn);
        inputPanel.add(viewBtn);
        inputPanel.add(updateBtn);
        inputPanel.add(deleteBtn);

        add(inputPanel, BorderLayout.NORTH);

        outputArea.setEditable(false);
        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        // Button Actions
        addBtn.addActionListener(e -> addStudent());
        viewBtn.addActionListener(e -> viewStudents());
        updateBtn.addActionListener(e -> updateStudent());
        deleteBtn.addActionListener(e -> deleteStudent());

        pack();
        setVisible(true);
    }

    private void addStudent() {
        try {
            int id = Integer.parseInt(idField.getText());
            String name = nameField.getText();
            int age = Integer.parseInt(ageField.getText());

            sms.addStudent(new Student(id, name, age));
            outputArea.setText("Student added successfully!\n");
        } catch (NumberFormatException ex) {
            outputArea.setText("Invalid input. Please enter numbers for ID and Age.\n");
        }
    }

    private void viewStudents() {
        StringBuilder sb = new StringBuilder();
        for (Student s : sms.getAllStudents()) {
            sb.append(s.toString()).append("\n");
        }
        outputArea.setText(sb.toString());
    }

    private void updateStudent() {
        try {
            int id = Integer.parseInt(idField.getText());
            String name = nameField.getText();
            int age = Integer.parseInt(ageField.getText());

            sms.updateStudent(id, name, age);
            outputArea.setText("Student updated successfully!\n");
        } catch (NumberFormatException ex) {
            outputArea.setText("Invalid input. Please enter numbers for ID and Age.\n");
        }
    }

    private void deleteStudent() {
        try {
            int id = Integer.parseInt(idField.getText());
            sms.deleteStudent(id);
            outputArea.setText("Student deleted successfully!\n");
        } catch (NumberFormatException ex) {
            outputArea.setText("Invalid input. Please enter a number for ID.\n");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(StudentManagementGUI::new);
    }
}
