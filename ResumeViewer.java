import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;
import java.util.regex.*;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

public class ResumeViewer extends JFrame {

    private JTable table;
    private DefaultTableModel model;
    private JTextField searchField;
    private JLabel statusLabel;

    public ResumeViewer() {

        setTitle("Resume Analyzer and Viewer");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        // Title
        JLabel title = new JLabel(
                "Resume Analyzer and Viewer",
                SwingConstants.CENTER);

        title.setFont(new Font("Arial", Font.BOLD, 24));

        // Buttons Panel
        JPanel topPanel = new JPanel();

        JButton uploadButton = new JButton("Upload Resume");

        searchField = new JTextField(20);

        JButton searchButton = new JButton("Search");

        topPanel.add(uploadButton);
        topPanel.add(new JLabel("Keyword:"));
        topPanel.add(searchField);
        topPanel.add(searchButton);

        JPanel northPanel = new JPanel(new BorderLayout());

        northPanel.add(title, BorderLayout.NORTH);
        northPanel.add(topPanel, BorderLayout.SOUTH);

        add(northPanel, BorderLayout.NORTH);

        // Table
        model = new DefaultTableModel() {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        model.addColumn("Category");
        model.addColumn("Details");

        table = new JTable(model);

        table.setRowHeight(25);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        JScrollPane scrollPane = new JScrollPane(table);

        add(scrollPane, BorderLayout.CENTER);

        // Status Bar
        statusLabel = new JLabel("No Resume Loaded");

        add(statusLabel, BorderLayout.SOUTH);

        // Button Actions
        uploadButton.addActionListener(e -> openResume());

        searchButton.addActionListener(e -> searchData());

        setVisible(true);
    }

    private void openResume() {

        JFileChooser chooser = new JFileChooser();

        int result = chooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {

            File file = chooser.getSelectedFile();

            loadPDF(file);
        }
    }

    private void loadPDF(File file) {

        try {

            model.setRowCount(0);

            PDDocument document = Loader.loadPDF(file);

            PDFTextStripper stripper = new PDFTextStripper();

            String text = stripper.getText(document);

            document.close();

            extractData(text, file);

            statusLabel.setText(
                    "Resume Loaded Successfully : "
                            + file.getName());

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error : " + e.getMessage());
        }
    }

    private void extractData(String text, File file) {

        // File Name
        addRow("File Name", file.getName());

        // Candidate Name Detection
        String candidateName = "Not Found";

        String[] lines = text.split("\\r?\\n");

        String[] headings = {
                "profile summary",
                "summary",
                "objective",
                "education",
                "skills",
                "technical skills",
                "projects",
                "experience",
                "internship",
                "certifications",
                "achievements",
                "contact",
                "career objective",
                "declaration"
        };

        for (String line : lines) {

            line = line.trim();

            if (line.isEmpty())
                continue;

            String lower = line.toLowerCase();

            boolean isHeading = false;

            for (String heading : headings) {

                if (lower.contains(heading)) {
                    isHeading = true;
                    break;
                }
            }

            // Skip section headings
            if (isHeading)
                continue;

            // Skip email lines
            if (line.contains("@"))
                continue;

            // Skip phone number lines
            if (line.matches(".*\\d{10}.*"))
                continue;

            // Short line assumed as candidate name
            if (line.length() < 40) {
                candidateName = line;
                break;
            }
        }

        // Fallback: Use filename if name not found
        if (candidateName.equals("Not Found")) {

            candidateName = file.getName();

            candidateName = candidateName.replace(".pdf", "");
            candidateName = candidateName.replace("_RESUME", "");
            candidateName = candidateName.replace("_", " ");
        }

        addRow("Candidate Name", candidateName);

        // Email Extraction
        Pattern emailPattern =
                Pattern.compile(
                        "[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}");

        Matcher emailMatcher =
                emailPattern.matcher(text);

        if (emailMatcher.find()) {

            addRow("Email",
                    emailMatcher.group());
        }

        // Phone Extraction
        Pattern phonePattern =
                Pattern.compile("\\b\\d{10}\\b");

        Matcher phoneMatcher =
                phonePattern.matcher(text);

        if (phoneMatcher.find()) {

            addRow("Phone",
                    phoneMatcher.group());
        }

        // Skills Detection
        String[] skills = {
                "Java",
                "Python",
                "SQL",
                "HTML",
                "CSS",
                "JavaScript",
                "Spring Boot",
                "React",
                "C",
                "C++",
                "MySQL",
                "MongoDB"
        };

        StringBuilder skillList =
                new StringBuilder();

        int count = 0;

        for (String skill : skills) {

            if (text.toLowerCase()
                    .contains(skill.toLowerCase())) {

                skillList.append(skill)
                        .append(", ");

                count++;
            }
        }

        if (count > 0) {

            String skillsText =
                    skillList.toString();

            if (skillsText.endsWith(", ")) {

                skillsText =
                        skillsText.substring(
                                0,
                                skillsText.length() - 2);
            }

            addRow("Skills", skillsText);

            addRow("Total Skills",
                    String.valueOf(count));
        }

        // Education
        if (text.toLowerCase().contains("engineering")
                || text.toLowerCase().contains("b.e")
                || text.toLowerCase().contains("bachelor")) {

            addRow("Education",
                    "Bachelor of Engineering");
        }

        // Internship
        if (text.toLowerCase().contains("gqt")) {

            addRow("Internship",
                    "Full Stack Java Developer Intern - GQT");
        }

        // Projects
        if (text.toLowerCase().contains("emotion")) {

            addRow("Project",
                    "Real Time Emotion Recognition");
        }

        if (text.toLowerCase().contains("budget")) {

            addRow("Project",
                    "Budget & Expense Tracker");
        }

        // Resume Score
        addRow("Resume Score",
                (count * 10) + "%");
    }

    private void addRow(String category, String details) {

        model.addRow(new Object[]{
                category,
                details
        });
    }

    private void searchData() {

        String keyword =
                searchField.getText()
                        .trim()
                        .toLowerCase();

        if (keyword.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Enter a keyword to search");

            return;
        }

        for (int i = 0; i < table.getRowCount(); i++) {

            String value =
                    table.getValueAt(i, 1)
                            .toString()
                            .toLowerCase();

            if (value.contains(keyword)) {

                table.setRowSelectionInterval(i, i);

                table.scrollRectToVisible(
                        table.getCellRect(i, 0, true));

                return;
            }
        }

        JOptionPane.showMessageDialog(
                this,
                "Keyword Not Found");
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(
                ResumeViewer::new);
    }
}