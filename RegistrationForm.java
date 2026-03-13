import javax.swing.*;
import java.awt.*;

public class RegistrationForm extends JFrame {

    JTextField txtFirstName, txtSurname;
    JRadioButton male, female;
    JCheckBox english, kinyarwanda;
    JComboBox<String> countryBox;
    JTextArea txtRecommendation;
    JButton submit, cancel;

    public RegistrationForm() {

        setTitle("Registration Form");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Main panel
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        panel.setBackground(new Color(220, 240, 255));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5); // spacing
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // ===== Components =====

        JLabel lblFirstName = new JLabel("First Name:");
        JLabel lblSurname = new JLabel("Surname:");
        JLabel lblGender = new JLabel("Gender:");
        JLabel lblLanguage = new JLabel("Language:");
        JLabel lblCountry = new JLabel("Country:");

        txtFirstName = new JTextField(15);
        txtSurname = new JTextField(15);

        // Gender
        male = new JRadioButton("Male");
        female = new JRadioButton("Female");

        ButtonGroup group = new ButtonGroup();
        group.add(male);
        group.add(female);

        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));

        genderPanel.add(female);

        // Language
        english = new JCheckBox("English");
        kinyarwanda = new JCheckBox("Kinyarwanda");

        JPanel langPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        langPanel.add(english);
        langPanel.add(kinyarwanda);

        // Country
        String[] countries = {
                "Select Country",
                "Rwanda",
                "Kenya",
                "Uganda",
                "Tanzania",
                "Burundi",
                "Nigeria"
        };

        countryBox = new JComboBox<>(countries);

        // recommandations
        JLabel lblRecommendation = new JLabel("Recommendation:");

        txtRecommendation = new JTextArea(5, 20); // bigger writing area
        txtRecommendation.setLineWrap(true);
        txtRecommendation.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(
                txtRecommendation,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        // Buttons
        submit = new JButton("Submit");
        cancel = new JButton("Cancel");

        submit.setBackground(Color.BLUE);
        submit.setForeground(Color.WHITE); // text color

        cancel.setBackground(Color.RED);
        cancel.setForeground(Color.WHITE); // text color

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(submit);
        buttonPanel.add(cancel);

        // ===== Layout =====

        // Row 1
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(lblFirstName, gbc);

        gbc.gridx = 1;
        panel.add(txtFirstName, gbc);

        // Row 2
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(lblSurname, gbc);

        gbc.gridx = 1;
        panel.add(txtSurname, gbc);

        // Row 3
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(lblGender, gbc);

        gbc.gridx = 1;
        panel.add(genderPanel, gbc);

        // Row 4
        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(lblLanguage, gbc);

        gbc.gridx = 1;
        panel.add(langPanel, gbc);

        // Row 5
        gbc.gridx = 0;
        gbc.gridy = 4;
        panel.add(lblCountry, gbc);

        gbc.gridx = 1;
        panel.add(countryBox, gbc);

        // Row 6 Recommandations
        // Row 6 - Recommendation
        gbc.gridx = 0;
        gbc.gridy = 5;
        panel.add(lblRecommendation, gbc);

        gbc.gridx = 1;
        panel.add(scrollPane, gbc);

        // Row 7 (Buttons)
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;

        panel.add(buttonPanel, gbc);

        // Add panel
        add(panel);

        pack(); // Auto fit size
        setLocationRelativeTo(null);

        // ===== Actions =====

        submit.addActionListener(e -> {

            String fname = txtFirstName.getText();
            String sname = txtSurname.getText();
            String recommendation = txtRecommendation.getText();

            if (!fname.matches("[a-zA-Z]+")) {
                JOptionPane.showMessageDialog(this,
                        "First Name must contain letters only!");
                return;
            }

            if (!sname.matches("[a-zA-Z]+")) {
                JOptionPane.showMessageDialog(this,
                        "Surname must contain letters only!");
                return;
            }

            String gender = male.isSelected() ? "Male" : female.isSelected() ? "Female" : "None";

            String lang = "";
            if (english.isSelected())
                lang += "English ";
            if (kinyarwanda.isSelected())
                lang += "Kinyarwanda ";

            String country = countryBox.getSelectedItem().toString();

            JOptionPane.showMessageDialog(this,
                    "First Name: " + fname +
                            "\nSurname: " + sname +
                            "\nGender: " + gender +
                            "\nLanguage: " + lang +
                            "\nCountry: " + country +
                            "\nComment: " + recommendation);
        });

        cancel.addActionListener(e -> {

            txtFirstName.setText("");
            txtSurname.setText("");
            group.clearSelection();
            english.setSelected(false);
            kinyarwanda.setSelected(false);
            countryBox.setSelectedIndex(0);
            txtRecommendation.setText("");

        });
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new RegistrationForm().setVisible(true);
        });
    }
}