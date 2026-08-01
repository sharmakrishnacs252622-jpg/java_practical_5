package studentresumeform;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;

public class StudentResumeForm extends JFrame implements ActionListener {

    JTextField nameField, emailField, phoneField, dobField;
    JTextArea addressArea, summaryArea;
    JRadioButton male, female, other;
    JComboBox<String> educationBox;
    JCheckBox java, python, cpp, html;
    JButton submitButton, clearButton;
    ButtonGroup genderGroup;

    // ===== Theme colors =====
    Color headerTop = new Color(46, 125, 50);
    Color headerBottom = new Color(27, 94, 32);
    Color bgGreen = new Color(240, 249, 240);
    Color fieldBorder = new Color(165, 214, 167);
    Color labelColor = new Color(33, 66, 34);
    Color submitColor = new Color(67, 160, 71);
    Color clearColor = new Color(229, 57, 53);

    Font labelFont = new Font("Segoe UI", Font.BOLD, 14);
    Font fieldFont = new Font("Segoe UI", Font.PLAIN, 14);

    final int FIELD_WIDTH = 300;
    final int FIELD_HEIGHT = 36;

    public StudentResumeForm() {
        setTitle("Student Resume Form");
        setSize(650, 830);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // ===== Gradient Header =====
        JPanel headerPanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, headerTop, 0, getHeight(), headerBottom);
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        headerPanel.setPreferredSize(new Dimension(650, 80));
        headerPanel.setLayout(new GridBagLayout());
        JLabel title = new JLabel("My Resume (S110)");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        headerPanel.add(title);
        add(headerPanel, BorderLayout.NORTH);

        // ===== Main form panel =====
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(bgGreen);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 20, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 0, 12, 15);
        gbc.anchor = GridBagConstraints.WEST;

        int row = 0;

        addLabel(mainPanel, gbc, row, "Full Name");
        nameField = new JTextField();
        styleField(nameField);
        addField(mainPanel, gbc, row++, nameField);

        addLabel(mainPanel, gbc, row, "Gender");
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        genderPanel.setBackground(bgGreen);
        male = new JRadioButton("Male");
        female = new JRadioButton("Female");
        other = new JRadioButton("Other");
        for (JRadioButton rb : new JRadioButton[]{male, female, other}) {
            rb.setBackground(bgGreen);
            rb.setFont(fieldFont);
            rb.setFocusPainted(false);
            rb.setCursor(new Cursor(Cursor.HAND_CURSOR));
        }
        genderGroup = new ButtonGroup();
        genderGroup.add(male);
        genderGroup.add(female);
        genderGroup.add(other);
        genderPanel.add(male);
        genderPanel.add(female);
        genderPanel.add(other);
        addField(mainPanel, gbc, row++, genderPanel);

        addLabel(mainPanel, gbc, row, "Date of Birth (dd/mm/yyyy)");
        dobField = new JTextField();
        styleField(dobField);
        addField(mainPanel, gbc, row++, dobField);

        addLabel(mainPanel, gbc, row, "Email");
        emailField = new JTextField();
        styleField(emailField);
        addField(mainPanel, gbc, row++, emailField);

        addLabel(mainPanel, gbc, row, "Phone Number");
        phoneField = new JTextField();
        styleField(phoneField);
        addField(mainPanel, gbc, row++, phoneField);

        addLabel(mainPanel, gbc, row, "Address");
        addressArea = new JTextArea(2, 20);
        styleTextArea(addressArea);
        JScrollPane scroll1 = new JScrollPane(addressArea);
        scroll1.setPreferredSize(new Dimension(FIELD_WIDTH, 55));
        scroll1.setBorder(BorderFactory.createLineBorder(fieldBorder, 1, true));
        addField(mainPanel, gbc, row++, scroll1);

        addLabel(mainPanel, gbc, row, "Education");
        String[] degrees = {"Select", "High School", "Diploma", "BSC", "BCA", "B.COM", "MSC", "MCA"};
        educationBox = new JComboBox<>(degrees);
        educationBox.setFont(fieldFont);
        educationBox.setBackground(Color.WHITE);
        educationBox.setPreferredSize(new Dimension(FIELD_WIDTH, FIELD_HEIGHT));
        educationBox.setCursor(new Cursor(Cursor.HAND_CURSOR));
        addField(mainPanel, gbc, row++, educationBox);

        addLabel(mainPanel, gbc, row, "Skills");
        JPanel skillPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        skillPanel.setBackground(bgGreen);
        java = new JCheckBox("Java");
        python = new JCheckBox("Python");
        cpp = new JCheckBox("C++");
        html = new JCheckBox("HTML/CSS");
        for (JCheckBox cb : new JCheckBox[]{java, python, cpp, html}) {
            cb.setBackground(bgGreen);
            cb.setFont(fieldFont);
            cb.setFocusPainted(false);
            cb.setCursor(new Cursor(Cursor.HAND_CURSOR));
        }
        skillPanel.add(java);
        skillPanel.add(python);
        skillPanel.add(cpp);
        skillPanel.add(html);
        addField(mainPanel, gbc, row++, skillPanel);

        addLabel(mainPanel, gbc, row, "Resume Summary");
        summaryArea = new JTextArea(3, 20);
        styleTextArea(summaryArea);
        JScrollPane scroll2 = new JScrollPane(summaryArea);
        scroll2.setPreferredSize(new Dimension(FIELD_WIDTH, 70));
        scroll2.setBorder(BorderFactory.createLineBorder(fieldBorder, 1, true));
        addField(mainPanel, gbc, row++, scroll2);

        // ===== Buttons =====
        submitButton = new RoundedButton("Submit", submitColor);
        clearButton = new RoundedButton("Clear", clearColor);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 25, 10));
        buttonPanel.setBackground(bgGreen);
        buttonPanel.add(submitButton);
        buttonPanel.add(clearButton);

        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(25, 0, 10, 0);
        mainPanel.add(buttonPanel, gbc);

        submitButton.addActionListener(this);
        clearButton.addActionListener(this);

        JScrollPane outerScroll = new JScrollPane(mainPanel);
        outerScroll.setBorder(null);
        outerScroll.getVerticalScrollBar().setUnitIncrement(16);
        add(outerScroll, BorderLayout.CENTER);

        getContentPane().setBackground(bgGreen);
        setVisible(true);
    }

    private void addLabel(JPanel panel, GridBagConstraints gbc, int row, String text) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        JLabel label = new JLabel(text);
        label.setFont(labelFont);
        label.setForeground(labelColor);
        panel.add(label, gbc);
    }

    private void addField(JPanel panel, GridBagConstraints gbc, int row, Component field) {
        gbc.gridx = 1;
        gbc.gridy = row;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        panel.add(field, gbc);
    }

    private void styleField(JTextField field) {
        field.setFont(fieldFont);
        field.setPreferredSize(new Dimension(FIELD_WIDTH, FIELD_HEIGHT));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(fieldBorder, 1, true),
                BorderFactory.createEmptyBorder(4, 10, 4, 10)));
    }

    private void styleTextArea(JTextArea area) {
        area.setFont(fieldFont);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setBorder(BorderFactory.createEmptyBorder(6, 8, 6, 8));
    }

    // ===== Custom rounded button class =====
    class RoundedButton extends JButton {
        Color bg;

        RoundedButton(String text, Color bg) {
            super(text);
            this.bg = bg;
            setFont(new Font("Segoe UI", Font.BOLD, 15));
            setForeground(Color.WHITE);
            setFocusPainted(false);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setCursor(new Cursor(Cursor.HAND_CURSOR));
            setPreferredSize(new Dimension(150, 45));
        }

        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getModel().isRollover() ? bg.darker() : bg);
            g2.fill(new RoundRectangle2D.Float(0, 0, getWidth() - 1, getHeight() - 1, 20, 20));
            g2.dispose();
            super.paintComponent(g);
        }
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == submitButton) {
            String name = nameField.getText();
            String dob = dobField.getText();
            String gender = male.isSelected() ? "Male" :
                    female.isSelected() ? "Female" :
                    other.isSelected() ? "Other" : "Not Selected";
            String email = emailField.getText();
            String phone = phoneField.getText();
            String address = addressArea.getText();
            String education = (String) educationBox.getSelectedItem();

            String skills = "";
            if (java.isSelected()) skills += "Java ";
            if (python.isSelected()) skills += "Python ";
            if (cpp.isSelected()) skills += "C++ ";
            if (html.isSelected()) skills += "HTML/CSS ";

            String summary = summaryArea.getText();

            String message = "Resume Submitted Successfully!\n\n"
                    + "Name: " + name + "\n"
                    + "DOB: " + dob + "\n"
                    + "Gender: " + gender + "\n"
                    + "Email: " + email + "\n"
                    + "Phone: " + phone + "\n"
                    + "Address: " + address + "\n"
                    + "Education: " + education + "\n"
                    + "Skills: " + skills + "\n"
                    + "Summary: " + summary;

            JOptionPane.showMessageDialog(this, message, "Resume Submitted", JOptionPane.INFORMATION_MESSAGE);

        } else if (e.getSource() == clearButton) {
            nameField.setText("");
            dobField.setText("");
            emailField.setText("");
            phoneField.setText("");
            addressArea.setText("");
            summaryArea.setText("");
            genderGroup.clearSelection();
            educationBox.setSelectedIndex(0);
            java.setSelected(false);
            python.setSelected(false);
            cpp.setSelected(false);
            html.setSelected(false);
        }
    }

    public static void main(String[] args) {
        StudentResumeForm studentResumeForm = new StudentResumeForm();
    }
}