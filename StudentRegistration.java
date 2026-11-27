import javax.swing.*;
import java.awt.*;

public class StudentRegistration extends JFrame {
    private JTextField nameField;
    private JTextField rollField;
    private JTextField departmentField;
    private JTextField emailField;
    private JTextField phoneField;
    private JRadioButton maleButton;
    private JRadioButton femaleButton;

    public StudentRegistration() {
        setTitle("Student Registration System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(520, 570);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(12, 12));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(22, 28, 22, 28));
        mainPanel.setBackground(new Color(245, 248, 252));

        JLabel heading = new JLabel("STUDENT REGISTRATION", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 22));
        heading.setForeground(new Color(31, 65, 114));
        mainPanel.add(heading, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(6, 2, 12, 16));
        formPanel.setBackground(new Color(245, 248, 252));

        nameField = addField(formPanel, "Student Name:");
        rollField = addField(formPanel, "Roll Number:");
        departmentField = addField(formPanel, "Department:");
        emailField = addField(formPanel, "Email Address:");
        phoneField = addField(formPanel, "Phone Number:");

        JLabel genderLabel = new JLabel("Gender:");
        genderLabel.setFont(new Font("Arial", Font.PLAIN, 15));
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        genderPanel.setBackground(new Color(245, 248, 252));
        maleButton = new JRadioButton("Male");
        femaleButton = new JRadioButton("Female");
        maleButton.setBackground(new Color(245, 248, 252));
        femaleButton.setBackground(new Color(245, 248, 252));
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleButton);
        genderGroup.add(femaleButton);
        genderPanel.add(maleButton);
        genderPanel.add(femaleButton);
        formPanel.add(genderLabel);
        formPanel.add(genderPanel);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        JButton registerButton = new JButton("Register");
        JButton clearButton = new JButton("Clear");
        registerButton.setFont(new Font("Arial", Font.BOLD, 15));
        clearButton.setFont(new Font("Arial", Font.BOLD, 15));
        registerButton.setBackground(new Color(31, 100, 180));
        registerButton.setForeground(Color.WHITE);
        clearButton.setBackground(new Color(230, 235, 242));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 16, 8));
        buttonPanel.setBackground(new Color(245, 248, 252));
        buttonPanel.add(registerButton);
        buttonPanel.add(clearButton);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        registerButton.addActionListener(e -> registerStudent());
        clearButton.addActionListener(e -> clearForm());

        setContentPane(mainPanel);
    }

    private JTextField addField(JPanel panel, String labelText) {
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Arial", Font.PLAIN, 15));
        JTextField field = new JTextField();
        field.setFont(new Font("Arial", Font.PLAIN, 14));
        panel.add(label);
        panel.add(field);
        return field;
    }

    private void registerStudent() {
        String name = nameField.getText().trim();
        String roll = rollField.getText().trim();
        String department = departmentField.getText().trim();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();
        String gender = maleButton.isSelected() ? "Male" :
                        femaleButton.isSelected() ? "Female" : "";

        if (name.isEmpty() || roll.isEmpty() || department.isEmpty()
                || email.isEmpty() || phone.isEmpty() || gender.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please complete all fields and select gender.",
                    "Missing Information", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!email.contains("@") || !email.contains(".")) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a valid email address.",
                    "Invalid Email", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!phone.matches("[0-9]{10}")) {
            JOptionPane.showMessageDialog(this,
                    "Phone number must contain exactly 10 digits.",
                    "Invalid Phone Number", JOptionPane.ERROR_MESSAGE);
            return;
        }

        JOptionPane.showMessageDialog(this,
                "Student registered successfully!\\nName: " + name
                + "\\nRoll Number: " + roll
                + "\\nDepartment: " + department
                + "\\nEmail: " + email
                + "\\nPhone: " + phone
                + "\\nGender: " + gender,
                "Registration Successful", JOptionPane.INFORMATION_MESSAGE);
    }

    private void clearForm() {
        nameField.setText("");
        rollField.setText("");
        departmentField.setText("");
        emailField.setText("");
        phoneField.setText("");
        maleButton.setSelected(false);
        femaleButton.setSelected(false);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentRegistration().setVisible(true));
    }
}
