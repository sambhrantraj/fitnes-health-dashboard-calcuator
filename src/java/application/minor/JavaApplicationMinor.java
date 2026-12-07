package javaapplication.sambhrant;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

class FitnessDashboardApp extends JFrame {

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel cardPanel = new JPanel(cardLayout);

    // Input screen fields
    private JTextField txtAge;
    private JRadioButton rdoMale;
    private JRadioButton rdoFemale;
    private JTextField txtHeight;
    private JTextField txtWeight;
    private JComboBox<String> cmbActivity;

    // Stored health metrics
    private int ageVal;
    private String genderVal = "";
    private double heightCmVal;
    private double weightKgVal;
    private String activityVal = "Lightly Active";
    private double bmiVal;
    private String bmiCategoryVal = "--";
    private double maintenanceCaloriesVal;
    private double waterLitersVal;

    // BMI screen labels
    private JLabel lblBmiValue;
    private JLabel lblBmiCategory;

    // Calorie screen labels
    private JLabel lblCalorieActivity;
    private JLabel lblMaintenanceCal;
    private JLabel lblGainCal;
    private JLabel lblLossCal;

    // Water screen labels
    private JLabel lblWaterLiters;
    private JLabel lblWaterGlasses;

    // Summary screen area
    private JTextArea txtSummaryArea;

    private final Color bgSoftBlue = new Color(240, 247, 255);
    private final Color cardWhite = new Color(255, 255, 255);
    private final Color navyText = new Color(15, 44, 89);
    private final Color tealAccent = new Color(20, 160, 145);

    public FitnessDashboardApp() {
        setTitle("Fitness and Health Dashboard Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setMinimumSize(new Dimension(820, 620));

        cardPanel.setBackground(bgSoftBlue);
        cardPanel.add(createWelcomeScreen(), "welcomeCard");
        cardPanel.add(createInputScreen(), "inputCard");
        cardPanel.add(createBmiScreen(), "bmiCard");
        cardPanel.add(createCalorieScreen(), "calorieCard");
        cardPanel.add(createWaterScreen(), "waterCard");
        cardPanel.add(createSummaryScreen(), "summaryCard");

        setLayout(new BorderLayout());
        add(cardPanel, BorderLayout.CENTER);

        cardLayout.show(cardPanel, "welcomeCard");
    }

    private JPanel createWelcomeScreen() {
        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(bgSoftBlue);

        JPanel panel = new JPanel(null);
        panel.setPreferredSize(new Dimension(750, 520));
        panel.setBackground(bgSoftBlue);

        JLabel lblTitle = new JLabel("Fitness and Health Dashboard Calculator");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 34));
        lblTitle.setForeground(navyText);
        lblTitle.setBounds(20, 30, 710, 50);
        panel.add(lblTitle);

        JTextArea txtDesc = new JTextArea(
                "Fitness and Health Dashboard Calculator is an interactive Java Swing desktop application built to help users check and understand key daily wellness metrics in one unified place. It guides users step by step through Body Mass Index (BMI) estimation, Daily Calorie estimation across three activity levels starting from Lightly Active, Daily Water Intake estimation, and a complete Health Summary view.\n\nDeveloped by: Sambhrant Raj Pandey"
        );
        txtDesc.setEditable(false);
        txtDesc.setLineWrap(true);
        txtDesc.setWrapStyleWord(true);
        txtDesc.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        txtDesc.setForeground(new Color(30, 41, 59));
        txtDesc.setBackground(cardWhite);
        txtDesc.setMargin(new Insets(16, 18, 16, 18));

        JScrollPane scrollPane = new JScrollPane(txtDesc);
        scrollPane.setBounds(20, 110, 710, 220);
        panel.add(scrollPane);

        JButton btnStart = new JButton("Start");
        btnStart.setFont(new Font("Segoe UI", Font.BOLD, 18));
        btnStart.setBackground(tealAccent);
        btnStart.setForeground(cardWhite);
        btnStart.setFocusPainted(false);
        btnStart.setBounds(300, 370, 150, 45);
        btnStart.addActionListener(e -> cardLayout.show(cardPanel, "inputCard"));
        panel.add(btnStart);

        wrapper.add(panel);
        return wrapper;
    }

    private JPanel createInputScreen() {
        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(bgSoftBlue);

        JPanel panel = new JPanel(null);
        panel.setPreferredSize(new Dimension(750, 520));
        panel.setBackground(cardWhite);

        JLabel lblTitle = new JLabel("Enter Your Health Details");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblTitle.setForeground(navyText);
        lblTitle.setBounds(80, 40, 500, 40);
        panel.add(lblTitle);

        // Age
        JLabel lblAge = new JLabel("Age");
        lblAge.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblAge.setForeground(navyText);
        lblAge.setBounds(80, 120, 120, 32);
        panel.add(lblAge);

        txtAge = new JTextField();
        txtAge.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        txtAge.setBounds(220, 120, 180, 35);
        panel.add(txtAge);

        // Gender
        JLabel lblGender = new JLabel("Gender");
        lblGender.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblGender.setForeground(navyText);
        lblGender.setBounds(80, 180, 120, 32);
        panel.add(lblGender);

        rdoMale = new JRadioButton("Male");
        rdoMale.setFont(new Font("Segoe UI", Font.PLAIN, 17));
        rdoMale.setBackground(cardWhite);
        rdoMale.setBounds(220, 180, 95, 32);

        rdoFemale = new JRadioButton("Female");
        rdoFemale.setFont(new Font("Segoe UI", Font.PLAIN, 17));
        rdoFemale.setBackground(cardWhite);
        rdoFemale.setBounds(325, 180, 110, 32);

        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(rdoMale);
        genderGroup.add(rdoFemale);

        panel.add(rdoMale);
        panel.add(rdoFemale);

        // Height
        JLabel lblHeight = new JLabel("Height (cm)");
        lblHeight.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblHeight.setForeground(navyText);
        lblHeight.setBounds(80, 240, 130, 32);
        panel.add(lblHeight);

        txtHeight = new JTextField();
        txtHeight.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        txtHeight.setBounds(220, 240, 180, 35);
        panel.add(txtHeight);

        // Weight
        JLabel lblWeight = new JLabel("Weight (kg)");
        lblWeight.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblWeight.setForeground(navyText);
        lblWeight.setBounds(80, 300, 130, 32);
        panel.add(lblWeight);

        txtWeight = new JTextField();
        txtWeight.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        txtWeight.setBounds(220, 300, 180, 35);
        panel.add(txtWeight);

        // Activity Level (3 levels starting from Lightly Active)
        JLabel lblActivity = new JLabel("Activity Level");
        lblActivity.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblActivity.setForeground(navyText);
        lblActivity.setBounds(80, 360, 140, 32);
        panel.add(lblActivity);

        cmbActivity = new JComboBox<>(new String[]{
            "Lightly Active",
            "Moderately Active",
            "Very Active"
        });
        cmbActivity.setFont(new Font("Segoe UI", Font.PLAIN, 17));
        cmbActivity.setBackground(cardWhite);
        cmbActivity.setBounds(240, 360, 220, 36);
        panel.add(cmbActivity);

        // Next Button
        JButton btnNextInput = new JButton("Next");
        btnNextInput.setFont(new Font("Segoe UI", Font.BOLD, 18));
        btnNextInput.setBackground(tealAccent);
        btnNextInput.setForeground(cardWhite);
        btnNextInput.setFocusPainted(false);
        btnNextInput.setBounds(240, 435, 160, 42);
        btnNextInput.addActionListener(e -> calculateMetricsAndShowBmi());
        panel.add(btnNextInput);

        wrapper.add(panel);
        return wrapper;
    }

    private JPanel createBmiScreen() {
        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(bgSoftBlue);

        JPanel panel = new JPanel(null);
        panel.setPreferredSize(new Dimension(750, 520));
        panel.setBackground(cardWhite);

        JLabel lblBmiTitle = new JLabel("Body Mass Index (BMI) Calculator");
        lblBmiTitle.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblBmiTitle.setForeground(navyText);
        lblBmiTitle.setBounds(50, 40, 620, 40);
        panel.add(lblBmiTitle);

        lblBmiValue = new JLabel("Your BMI: --");
        lblBmiValue.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblBmiValue.setForeground(navyText);
        lblBmiValue.setBounds(80, 140, 520, 38);
        panel.add(lblBmiValue);

        lblBmiCategory = new JLabel("Category: --");
        lblBmiCategory.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblBmiCategory.setForeground(tealAccent);
        lblBmiCategory.setBounds(80, 200, 520, 36);
        panel.add(lblBmiCategory);

        JButton btnBackToInput = new JButton("Back");
        btnBackToInput.setFont(new Font("Segoe UI", Font.BOLD, 17));
        btnBackToInput.setBounds(80, 420, 150, 42);
        btnBackToInput.addActionListener(e -> cardLayout.show(cardPanel, "inputCard"));
        panel.add(btnBackToInput);

        JButton btnToCalorie = new JButton("Next: Calorie");
        btnToCalorie.setFont(new Font("Segoe UI", Font.BOLD, 17));
        btnToCalorie.setBackground(tealAccent);
        btnToCalorie.setForeground(cardWhite);
        btnToCalorie.setFocusPainted(false);
        btnToCalorie.setBounds(260, 420, 190, 42);
        btnToCalorie.addActionListener(e -> {
            updateCalorieScreen();
            cardLayout.show(cardPanel, "calorieCard");
        });
        panel.add(btnToCalorie);

        wrapper.add(panel);
        return wrapper;
    }

    private JPanel createCalorieScreen() {
        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(bgSoftBlue);

        JPanel panel = new JPanel(null);
        panel.setPreferredSize(new Dimension(750, 520));
        panel.setBackground(cardWhite);

        JLabel lblTitle = new JLabel("Daily Calorie Calculator");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblTitle.setForeground(navyText);
        lblTitle.setBounds(50, 40, 620, 40);
        panel.add(lblTitle);

        lblCalorieActivity = new JLabel("Activity Level: --");
        lblCalorieActivity.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblCalorieActivity.setForeground(tealAccent);
        lblCalorieActivity.setBounds(80, 110, 580, 32);
        panel.add(lblCalorieActivity);

        lblMaintenanceCal = new JLabel("Maintenance Calories: -- kcal/day");
        lblMaintenanceCal.setFont(new Font("Segoe UI", Font.BOLD, 21));
        lblMaintenanceCal.setForeground(navyText);
        lblMaintenanceCal.setBounds(80, 165, 580, 36);
        panel.add(lblMaintenanceCal);

        lblGainCal = new JLabel("Healthy Weight Gain (+350 kcal): -- kcal/day");
        lblGainCal.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        lblGainCal.setForeground(new Color(30, 41, 59));
        lblGainCal.setBounds(80, 220, 580, 32);
        panel.add(lblGainCal);

        lblLossCal = new JLabel("Weight Loss (-400 kcal): -- kcal/day");
        lblLossCal.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        lblLossCal.setForeground(new Color(30, 41, 59));
        lblLossCal.setBounds(80, 265, 580, 32);
        panel.add(lblLossCal);

        JButton btnBackToBmi = new JButton("Back");
        btnBackToBmi.setFont(new Font("Segoe UI", Font.BOLD, 17));
        btnBackToBmi.setBounds(80, 420, 150, 42);
        btnBackToBmi.addActionListener(e -> cardLayout.show(cardPanel, "bmiCard"));
        panel.add(btnBackToBmi);

        JButton btnToWater = new JButton("Next: Water");
        btnToWater.setFont(new Font("Segoe UI", Font.BOLD, 17));
        btnToWater.setBackground(tealAccent);
        btnToWater.setForeground(cardWhite);
        btnToWater.setFocusPainted(false);
        btnToWater.setBounds(260, 420, 190, 42);
        btnToWater.addActionListener(e -> {
            updateWaterScreen();
            cardLayout.show(cardPanel, "waterCard");
        });
        panel.add(btnToWater);

        wrapper.add(panel);
        return wrapper;
    }

    private JPanel createWaterScreen() {
        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(bgSoftBlue);

        JPanel panel = new JPanel(null);
        panel.setPreferredSize(new Dimension(750, 520));
        panel.setBackground(cardWhite);

        JLabel lblTitle = new JLabel("Daily Water Intake Calculator");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblTitle.setForeground(navyText);
        lblTitle.setBounds(50, 40, 620, 40);
        panel.add(lblTitle);

        lblWaterLiters = new JLabel("Recommended Water: -- L / day");
        lblWaterLiters.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblWaterLiters.setForeground(navyText);
        lblWaterLiters.setBounds(80, 150, 580, 38);
        panel.add(lblWaterLiters);

        lblWaterGlasses = new JLabel("Approx. Glasses (250 ml): -- glasses");
        lblWaterGlasses.setFont(new Font("Segoe UI", Font.BOLD, 19));
        lblWaterGlasses.setForeground(tealAccent);
        lblWaterGlasses.setBounds(80, 210, 580, 34);
        panel.add(lblWaterGlasses);

        JButton btnBackToCalorie = new JButton("Back");
        btnBackToCalorie.setFont(new Font("Segoe UI", Font.BOLD, 17));
        btnBackToCalorie.setBounds(80, 420, 150, 42);
        btnBackToCalorie.addActionListener(e -> cardLayout.show(cardPanel, "calorieCard"));
        panel.add(btnBackToCalorie);

        JButton btnToSummary = new JButton("Next: Summary");
        btnToSummary.setFont(new Font("Segoe UI", Font.BOLD, 17));
        btnToSummary.setBackground(tealAccent);
        btnToSummary.setForeground(cardWhite);
        btnToSummary.setFocusPainted(false);
        btnToSummary.setBounds(260, 420, 200, 42);
        btnToSummary.addActionListener(e -> {
            updateSummaryScreen();
            cardLayout.show(cardPanel, "summaryCard");
        });
        panel.add(btnToSummary);

        wrapper.add(panel);
        return wrapper;
    }

    private JPanel createSummaryScreen() {
        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(bgSoftBlue);

        JPanel panel = new JPanel(null);
        panel.setPreferredSize(new Dimension(750, 520));
        panel.setBackground(cardWhite);

        JLabel lblTitle = new JLabel("Health Summary");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblTitle.setForeground(navyText);
        lblTitle.setBounds(50, 35, 620, 40);
        panel.add(lblTitle);

        txtSummaryArea = new JTextArea();
        txtSummaryArea.setEditable(false);
        txtSummaryArea.setFont(new Font("Segoe UI", Font.PLAIN, 17));
        txtSummaryArea.setForeground(new Color(30, 41, 59));
        txtSummaryArea.setBackground(bgSoftBlue);
        txtSummaryArea.setMargin(new Insets(14, 16, 14, 16));

        JScrollPane scrollPane = new JScrollPane(txtSummaryArea);
        scrollPane.setBounds(50, 90, 650, 300);
        panel.add(scrollPane);

        JButton btnBackToWater = new JButton("Back");
        btnBackToWater.setFont(new Font("Segoe UI", Font.BOLD, 17));
        btnBackToWater.setBounds(80, 420, 150, 42);
        btnBackToWater.addActionListener(e -> cardLayout.show(cardPanel, "waterCard"));
        panel.add(btnBackToWater);

        JButton btnRestart = new JButton("Start Over");
        btnRestart.setFont(new Font("Segoe UI", Font.BOLD, 17));
        btnRestart.setBackground(tealAccent);
        btnRestart.setForeground(cardWhite);
        btnRestart.setFocusPainted(false);
        btnRestart.setBounds(260, 420, 180, 42);
        btnRestart.addActionListener(e -> cardLayout.show(cardPanel, "welcomeCard"));
        panel.add(btnRestart);

        wrapper.add(panel);
        return wrapper;
    }

    private void calculateMetricsAndShowBmi() {
        String ageText = txtAge.getText().trim();
        String heightText = txtHeight.getText().trim();
        String weightText = txtWeight.getText().trim();

        String gender = "";
        if (rdoMale.isSelected()) {
            gender = "Male";
        } else if (rdoFemale.isSelected()) {
            gender = "Female";
        }

        if (ageText.isEmpty() || heightText.isEmpty() || weightText.isEmpty() || gender.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please fill Age, select Gender, and enter Height & Weight.",
                    "Missing Details",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        try {
            int age = Integer.parseInt(ageText);
            double height = Double.parseDouble(heightText);
            double weight = Double.parseDouble(weightText);

            if (age <= 0 || height <= 0 || weight <= 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Age, Height, and Weight must be greater than 0.",
                        "Invalid Values",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            ageVal = age;
            genderVal = gender;
            heightCmVal = height;
            weightKgVal = weight;
            activityVal = cmbActivity.getSelectedItem().toString();

            double heightMeters = height / 100.0;
            bmiVal = weight / (heightMeters * heightMeters);

            if (bmiVal < 18.5) {
                bmiCategoryVal = "Underweight";
            } else if (bmiVal < 25.0) {
                bmiCategoryVal = "Normal weight";
            } else if (bmiVal < 30.0) {
                bmiCategoryVal = "Overweight";
            } else {
                bmiCategoryVal = "Obese";
            }

            // Mifflin-St Jeor BMR * 3 activity multipliers starting from Lightly Active
            double bmr = (10.0 * weightKgVal) + (6.25 * heightCmVal) - (5.0 * ageVal);
            bmr += "Male".equals(genderVal) ? 5.0 : -161.0;

            double multiplier;
            switch (activityVal) {
                case "Moderately Active":
                    multiplier = 1.55;
                    break;
                case "Very Active":
                    multiplier = 1.725;
                    break;
                case "Lightly Active":
                default:
                    multiplier = 1.375;
                    break;
            }
            maintenanceCaloriesVal = bmr * multiplier;

            // Water intake in liters (approx 35 ml/kg + activity adjustment)
            double activityBonus = "Very Active".equals(activityVal) ? 0.7 : ("Moderately Active".equals(activityVal) ? 0.4 : 0.2);
            waterLitersVal = (weightKgVal * 0.035) + activityBonus;

            lblBmiValue.setText(String.format("Your BMI: %.2f", bmiVal));
            lblBmiCategory.setText("Category: " + bmiCategoryVal);

            cardLayout.show(cardPanel, "bmiCard");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter valid numbers for Age, Height, and Weight.",
                    "Number Format Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void updateCalorieScreen() {
        lblCalorieActivity.setText("Activity Level: " + activityVal);
        lblMaintenanceCal.setText(String.format("Maintenance Calories: %.0f kcal/day", maintenanceCaloriesVal));
        lblGainCal.setText(String.format("Healthy Weight Gain (+350 kcal): %.0f kcal/day", maintenanceCaloriesVal + 350));
        lblLossCal.setText(String.format("Weight Loss (-400 kcal): %.0f kcal/day", Math.max(1200, maintenanceCaloriesVal - 400)));
    }

    private void updateWaterScreen() {
        int glasses = (int) Math.round((waterLitersVal * 1000.0) / 250.0);
        lblWaterLiters.setText(String.format("Recommended Water: %.2f L / day", waterLitersVal));
        lblWaterGlasses.setText("Approx. Glasses (250 ml): " + glasses + " glasses");
    }

    private void updateSummaryScreen() {
        int glasses = (int) Math.round((waterLitersVal * 1000.0) / 250.0);
        String summary = String.format(
                "Age: %d years   |   Gender: %s\n"
                + "Height: %.1f cm   |   Weight: %.1f kg\n"
                + "Activity Level: %s\n\n"
                + "BMI: %.2f (%s)\n"
                + "Maintenance Calories: %.0f kcal/day\n"
                + "Weight Gain Target (+350 kcal): %.0f kcal/day\n"
                + "Daily Water Intake: %.2f L (~%d glasses)",
                ageVal, genderVal, heightCmVal, weightKgVal, activityVal,
                bmiVal, bmiCategoryVal, maintenanceCaloriesVal,
                maintenanceCaloriesVal + 350, waterLitersVal, glasses
        );
        txtSummaryArea.setText(summary);
    }

    public static void main(String[] args) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ignored) {
        }

        SwingUtilities.invokeLater(() -> {
            FitnessDashboardApp app = new FitnessDashboardApp();
            app.setVisible(true);
        });
    }
}