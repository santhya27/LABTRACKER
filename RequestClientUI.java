package ui;

import javax.swing.*;
import client.RequestClient;

public class RequestClientUI extends JFrame {
    private JTextField nameField;
    private JTextArea issueArea;

    public RequestClientUI() {
        setTitle("Lab Maintenance Request Tracker");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(30, 30, 100, 30);
        add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(120, 30, 200, 30);
        add(nameField);

        JLabel issueLabel = new JLabel("Issue:");
        issueLabel.setBounds(30, 80, 100, 30);
        add(issueLabel);

        issueArea = new JTextArea();
        issueArea.setBounds(120, 80, 200, 100);
        add(issueArea);

        JButton submitBtn = new JButton("Submit");
        submitBtn.setBounds(150, 200, 100, 30);
        add(submitBtn);

        submitBtn.addActionListener(e -> {
            String name = nameField.getText();
            String issue = issueArea.getText();

            if (name.isEmpty() || issue.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields!");
                return;
            }

            RequestClient.sendRequest(name, issue);
            JOptionPane.showMessageDialog(this, "Request submitted successfully!");
            nameField.setText("");
            issueArea.setText("");
        });
    }

    public static void main(String[] args) {
        new RequestClientUI().setVisible(true);
    }
}