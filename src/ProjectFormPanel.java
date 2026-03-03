import javax.swing.*;
import java.awt.*;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ProjectFormPanel extends JPanel {

    private JTextField projectNameField;
    private JTextField teamLeaderField;
    private JComboBox<String> teamSizeBox;
    private JComboBox<String> projectTypeBox;
    private JTextField startDateField;

    public ProjectFormPanel() {

        setLayout(new GridLayout(7, 2, 10, 10));

        add(new JLabel("Project Name:"));
        projectNameField = new JTextField();
        add(projectNameField);

        add(new JLabel("Team Leader:"));
        teamLeaderField = new JTextField();
        add(teamLeaderField);

        add(new JLabel("Team Size:"));
        String[] teamSizes = {"Select", "1-3", "4-6", "7-10", "10+"};
        teamSizeBox = new JComboBox<>(teamSizes);
        add(teamSizeBox);

        add(new JLabel("Project Type:"));
        String[] projectTypes = {"Select", "Web", "Mobile", "Desktop", "API"};
        projectTypeBox = new JComboBox<>(projectTypes);
        add(projectTypeBox);

        add(new JLabel("Start Date (DD/MM/YYYY):"));
        startDateField = new JTextField();
        add(startDateField);

        JButton saveButton = new JButton("Save");
        JButton clearButton = new JButton("Clear");

        add(saveButton);
        add(clearButton);

        saveButton.addActionListener(e -> saveProject());
        clearButton.addActionListener(e -> clearFields());
    }

    private void saveProject() {

        String projectName = projectNameField.getText().trim();
        String teamLeader = teamLeaderField.getText().trim();
        String teamSize = (String) teamSizeBox.getSelectedItem();
        String projectType = (String) projectTypeBox.getSelectedItem();
        String startDate = startDateField.getText().trim();

        if (projectName.isEmpty() || teamLeader.isEmpty()
                || teamSize.equals("Select")
                || projectType.equals("Select")
                || startDate.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Please fill all fields!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        String recordTime = LocalDateTime.now().format(formatter);

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter("projects.txt", true))) {

            writer.write("=== Project Entry ===\n");
            writer.write("Project Name  : " + projectName + "\n");
            writer.write("Team Leader   : " + teamLeader + "\n");
            writer.write("Team Size     : " + teamSize + "\n");
            writer.write("Project Type  : " + projectType + "\n");
            writer.write("Start Date    : " + startDate + "\n");
            writer.write("Record Time   : " + recordTime + "\n");
            writer.write("====================\n\n");

            JOptionPane.showMessageDialog(this,
                    "Project saved successfully!");

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this,
                    "Error writing file!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearFields() {
        projectNameField.setText("");
        teamLeaderField.setText("");
        startDateField.setText("");
        teamSizeBox.setSelectedIndex(0);
        projectTypeBox.setSelectedIndex(0);
    }
}