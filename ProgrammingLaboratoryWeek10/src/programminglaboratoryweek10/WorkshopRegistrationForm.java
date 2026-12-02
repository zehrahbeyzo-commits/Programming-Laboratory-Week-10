package programminglaboratoryweek10;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class WorkshopRegistrationForm {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Workshop Registration Form");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(760, 340);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout(10, 10));

        JLabel titleLabel = new JLabel("Workshop registration");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 15, 0, 15));
        frame.add(titleLabel, BorderLayout.NORTH);

        JPanel mainPanel = new JPanel(new GridLayout(1, 3, 15, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));

        JLabel nameLabel = new JLabel("Participant name");
        nameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        JTextField nameField = new JTextField();
        nameField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        nameField.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel workshopLabel = new JLabel("Workshop");
        workshopLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        String[] workshops = {"Robotics - 150 TL", "Design - 100 TL", "Coding - 120 TL"};
        JComboBox<String> workshopComboBox = new JComboBox<>(workshops);
        workshopComboBox.setSelectedIndex(-1);
        workshopComboBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        workshopComboBox.setAlignmentX(Component.LEFT_ALIGNMENT);

        leftPanel.add(nameLabel);
        leftPanel.add(Box.createVerticalStrut(5));
        leftPanel.add(nameField);
        leftPanel.add(Box.createVerticalStrut(15));
        leftPanel.add(workshopLabel);
        leftPanel.add(Box.createVerticalStrut(5));
        leftPanel.add(workshopComboBox);

        JPanel middlePanel = new JPanel();
        middlePanel.setLayout(new BoxLayout(middlePanel, BoxLayout.Y_AXIS));

        JLabel sessionLabel = new JLabel("Session");
        sessionLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JRadioButton morningRadio = new JRadioButton("Morning");
        JRadioButton afternoonRadio = new JRadioButton("Afternoon");
        ButtonGroup sessionGroup = new ButtonGroup();
        sessionGroup.add(morningRadio);
        sessionGroup.add(afternoonRadio);

        JPanel sessionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        sessionPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        sessionPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        sessionPanel.add(morningRadio);
        sessionPanel.add(Box.createHorizontalStrut(10));
        sessionPanel.add(afternoonRadio);

        JLabel materialsLabel = new JLabel("Optional materials");
        materialsLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JCheckBox kitCheckBox = new JCheckBox("Materials kit (+30 TL)");
        kitCheckBox.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel feePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        feePanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        feePanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        JLabel totalFeeLabel = new JLabel("Total fee: ");
        totalFeeLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        JLabel totalFeeValueLabel = new JLabel("0 TL");
        totalFeeValueLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        feePanel.add(totalFeeLabel);
        feePanel.add(totalFeeValueLabel);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        buttonPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        buttonPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        JButton confirmButton = new JButton("Confirm");
        JButton clearButton = new JButton("Clear");
        buttonPanel.add(confirmButton);
        buttonPanel.add(Box.createHorizontalStrut(10));
        buttonPanel.add(clearButton);

        middlePanel.add(sessionLabel);
        middlePanel.add(Box.createVerticalStrut(5));
        middlePanel.add(sessionPanel);
        middlePanel.add(Box.createVerticalStrut(10));
        middlePanel.add(materialsLabel);
        middlePanel.add(Box.createVerticalStrut(5));
        middlePanel.add(kitCheckBox);
        middlePanel.add(Box.createVerticalStrut(15));
        middlePanel.add(feePanel);
        middlePanel.add(Box.createVerticalStrut(15));
        middlePanel.add(buttonPanel);

        JPanel rightPanel = new JPanel(new BorderLayout(5, 5));
        JLabel summaryLabel = new JLabel("Registration summary");
        JTextArea summaryArea = new JTextArea();
        summaryArea.setEditable(false);
        summaryArea.setLineWrap(true);
        summaryArea.setWrapStyleWord(true);
        summaryArea.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        JScrollPane scrollPane = new JScrollPane(summaryArea);

        rightPanel.add(summaryLabel, BorderLayout.NORTH);
        rightPanel.add(scrollPane, BorderLayout.CENTER);

        mainPanel.add(leftPanel);
        mainPanel.add(middlePanel);
        mainPanel.add(rightPanel);
        frame.add(mainPanel, BorderLayout.CENTER);

        JLabel warningLabel = new JLabel(" ");
        warningLabel.setForeground(Color.RED);
        warningLabel.setBorder(BorderFactory.createEmptyBorder(0, 15, 10, 15));
        frame.add(warningLabel, BorderLayout.SOUTH);

        ActionListener updateFeeListener = e -> {
            int index = workshopComboBox.getSelectedIndex();
            int total = 0;
            if (index == 0) {
                total = 150;
            } else if (index == 1) {
                total = 100;
            } else if (index == 2) {
                total = 120;
            }
            if (index != -1 && kitCheckBox.isSelected()) {
                total += 30;
            }
            totalFeeValueLabel.setText(total + " TL");
        };

        workshopComboBox.addActionListener(updateFeeListener);
        kitCheckBox.addActionListener(updateFeeListener);

        confirmButton.addActionListener(e -> {
            String name = nameField.getText().trim();
            if (name.isEmpty()) {
                warningLabel.setText("Enter participant name.");
                return;
            }
            int index = workshopComboBox.getSelectedIndex();
            if (index == -1) {
                warningLabel.setText("Select a workshop.");
                return;
            }
            if (!morningRadio.isSelected() && !afternoonRadio.isSelected()) {
                warningLabel.setText("Select a session.");
                return;
            }

            warningLabel.setText(" ");

            int totalFee = 0;
            if (index == 0) {
                totalFee = 150;
            } else if (index == 1) {
                totalFee = 100;
            } else if (index == 2) {
                totalFee = 120;
            }
            if (kitCheckBox.isSelected()) {
                totalFee += 30;
            }

            String selectedWorkshop = (String) workshopComboBox.getSelectedItem();
            String workshopName = selectedWorkshop.split(" - ")[0];
            String session = morningRadio.isSelected() ? "Morning" : "Afternoon";
            String kitChoice = kitCheckBox.isSelected() ? "Yes" : "No";

            summaryArea.setText(
                    "Name: " + name + "\n"
                    + "Workshop: " + workshopName + "\n"
                    + "Session: " + session + "\n"
                    + "Materials kit: " + kitChoice + "\n"
                    + "Total fee: " + totalFee + " TL"
            );
        });

        clearButton.addActionListener(e -> {
            nameField.setText("");
            workshopComboBox.setSelectedIndex(-1);
            sessionGroup.clearSelection();
            kitCheckBox.setSelected(false);
            warningLabel.setText(" ");
            summaryArea.setText("");
            totalFeeValueLabel.setText("0 TL");
        });

        frame.setVisible(true);
    }
}
