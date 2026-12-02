
package workshopregistrationform;
import javax.swing.*;
import java.awt.*;

public class WorkshopRegistrationForm extends JFrame {

    private static final int KIT_PRICE = 30;

    
    private static class Workshop {
        final String name;
        final int price;

        Workshop(String name, int price) {
            this.name = name;
            this.price = price;
        }

        @Override
        public String toString() {
            return name + " - " + price + " TL";
        }
    }

    
    private final JTextField nameField = new JTextField(15);
    private final JComboBox<Workshop> workshopCombo = new JComboBox<>(new Workshop[]{
            new Workshop("Robotics", 150),
            new Workshop("Design", 100),
            new Workshop("Coding", 120)
    });
    private final JRadioButton morningRadio = new JRadioButton("Morning");
    private final JRadioButton afternoonRadio = new JRadioButton("Afternoon");
    private final ButtonGroup sessionGroup = new ButtonGroup();
    private final JCheckBox kitCheck = new JCheckBox("Materials kit (+30 TL)");
    private final JLabel totalLabel = new JLabel("0 TL");
    private final JLabel warningLabel = new JLabel(" ");
    private final JTextArea summaryArea = new JTextArea(7, 22);
    private final JButton confirmButton = new JButton("Confirm");
    private final JButton clearButton = new JButton("Clear");

    public WorkshopRegistrationForm() {
        super("Workshop Registration");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        sessionGroup.add(morningRadio);
        sessionGroup.add(afternoonRadio);

        buildLayout();
        wireEvents();
        resetForm();

        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(null);
    }

    private void buildLayout() {
        
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Workshop registration"));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 6, 4, 6);
        c.anchor = GridBagConstraints.WEST;
        c.fill = GridBagConstraints.HORIZONTAL;

        c.gridx = 0; c.gridy = 0;
        form.add(new JLabel("Participant name"), c);
        c.gridx = 1; c.gridwidth = 2;
        form.add(nameField, c);

        c.gridx = 0; c.gridy = 1; c.gridwidth = 1;
        form.add(new JLabel("Workshop"), c);
        c.gridx = 1; c.gridwidth = 2;
        form.add(workshopCombo, c);

        c.gridx = 0; c.gridy = 2; c.gridwidth = 1;
        form.add(new JLabel("Session"), c);
        c.gridx = 1;
        form.add(morningRadio, c);
        c.gridx = 2;
        form.add(afternoonRadio, c);

        c.gridx = 0; c.gridy = 3; c.gridwidth = 3;
        form.add(kitCheck, c);

        c.gridy = 4;
        JPanel totalPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        JLabel totalTitle = new JLabel("Total fee   ");
        totalTitle.setFont(totalTitle.getFont().deriveFont(Font.BOLD));
        totalLabel.setFont(totalLabel.getFont().deriveFont(Font.BOLD, 16f));
        totalPanel.add(totalTitle);
        totalPanel.add(totalLabel);
        form.add(totalPanel, c);

        c.gridy = 5; c.gridwidth = 3;
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        buttons.add(confirmButton);
        buttons.add(clearButton);
        form.add(buttons, c);

        
        summaryArea.setEditable(false);
        summaryArea.setLineWrap(true);
        summaryArea.setWrapStyleWord(true);
        JPanel summary = new JPanel(new BorderLayout());
        summary.setBorder(BorderFactory.createTitledBorder("Registration summary"));
        summary.add(new JScrollPane(summaryArea), BorderLayout.CENTER);

        JPanel top = new JPanel(new GridLayout(1, 2, 10, 0));
        top.add(form);
        top.add(summary);

        
        warningLabel.setForeground(new Color(190, 30, 30));
        JPanel warningPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        warningPanel.add(warningLabel);

        JPanel root = new JPanel(new BorderLayout(0, 8));
        root.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        root.add(top, BorderLayout.CENTER);
        root.add(warningPanel, BorderLayout.SOUTH);
        setContentPane(root);
    }

    private void wireEvents() {
        
        workshopCombo.addActionListener(e -> updateFee());
        kitCheck.addActionListener(e -> updateFee());

        confirmButton.addActionListener(e -> confirmRegistration());
        clearButton.addActionListener(e -> resetForm());
    }

    
    private int calculateFee() {
        Workshop w = (Workshop) workshopCombo.getSelectedItem();
        if (w == null) {
            return 0;
        }
        return w.price + (kitCheck.isSelected() ? KIT_PRICE : 0);
    }

    private void updateFee() {
        totalLabel.setText(calculateFee() + " TL");
    }

    
    private void confirmRegistration() {
        String name = nameField.getText().trim();
        Workshop workshop = (Workshop) workshopCombo.getSelectedItem();
        boolean sessionChosen = morningRadio.isSelected() || afternoonRadio.isSelected();

        if (name.isEmpty()) {
            warningLabel.setText("Missing field: Participant name. Please enter a name.");
            return;
        }
        if (workshop == null) {
            warningLabel.setText("Missing field: Workshop. Please select a workshop.");
            return;
        }
        if (!sessionChosen) {
            warningLabel.setText("Select a session.");
            return;
        }

        
        warningLabel.setText(" ");
        String session = morningRadio.isSelected() ? "Morning" : "Afternoon";
        summaryArea.setText(
                "Name: " + name + "\n" +
                "Workshop: " + workshop.name + "\n" +
                "Session: " + session + "\n" +
                "Materials kit: " + (kitCheck.isSelected() ? "Yes" : "No") + "\n" +
                "Total fee: " + calculateFee() + " TL");
    }

    
    private void resetForm() {
        nameField.setText("");
        workshopCombo.setSelectedIndex(-1); 
        sessionGroup.clearSelection();      
        kitCheck.setSelected(false);
        summaryArea.setText("");
        warningLabel.setText(" ");
        updateFee();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new WorkshopRegistrationForm().setVisible(true));
    }
}
