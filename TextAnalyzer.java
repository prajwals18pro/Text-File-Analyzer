import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.Map;

public class TextAnalyzer extends JFrame {

private JTextArea resultArea;
private JLabel fileLabel;

public TextAnalyzer() {

    setTitle("Text File Analyzer");
    setSize(750, 550);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLocationRelativeTo(null);

    JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
    mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

    JLabel heading = new JLabel("TEXT FILE ANALYZER", JLabel.CENTER);
    heading.setFont(new Font("Arial", Font.BOLD, 26));

    JButton chooseButton = new JButton("Choose Text File");
    chooseButton.setFont(new Font("Arial", Font.BOLD, 16));

    fileLabel = new JLabel("No file selected", JLabel.CENTER);

    resultArea = new JTextArea();
    resultArea.setEditable(false);
    resultArea.setFont(new Font("Monospaced", Font.PLAIN, 14));

    JScrollPane scrollPane = new JScrollPane(resultArea);

    JPanel topPanel = new JPanel(new BorderLayout(10, 10));
    topPanel.add(heading, BorderLayout.NORTH);
    topPanel.add(chooseButton, BorderLayout.CENTER);
    topPanel.add(fileLabel, BorderLayout.SOUTH);

    mainPanel.add(topPanel, BorderLayout.NORTH);
    mainPanel.add(scrollPane, BorderLayout.CENTER);

    add(mainPanel);

    chooseButton.addActionListener(e -> chooseFile());
}

private void chooseFile() {

    JFileChooser chooser = new JFileChooser();

    chooser.setDialogTitle("Select a Text File");

    chooser.setFileFilter(
        new javax.swing.filechooser.FileNameExtensionFilter(
            "Text Files (*.txt)", "txt"
        )
    );

    int option = chooser.showOpenDialog(this);

    if (option == JFileChooser.APPROVE_OPTION) {

        File file = chooser.getSelectedFile();

        try {

            if (!file.isFile() || !file.canRead()) {
                throw new IOException("File is not readable.");
            }

            if (!file.getName().toLowerCase().endsWith(".txt")) {
                throw new IOException("Unsupported file format. Please select a .txt file.");
            }

            String content = Files.readString(
                file.toPath(), StandardCharsets.UTF_8
            );

            displayAnalysis(file, content);

        } catch (IOException ex) {

            JOptionPane.showMessageDialog(
                this,
                "Unable to read file: " + ex.getMessage(),
                "File Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
}

private void displayAnalysis(File file, String content) {

    int lines = content.isEmpty() ? 0 : content.split("\\R", -1).length;
    int words = WordFrequency.countWords(content);
    int characters = content.length();

    Map<String, Integer> frequency =
        WordFrequency.calculateFrequency(content);

    StringBuilder output = new StringBuilder();

    output.append("TEXT FILE ANALYSIS REPORT\n");
    output.append("==============================\n\n");

    output.append("File Name: ").append(file.getName()).append("\n");
    output.append("Total Lines: ").append(lines).append("\n");
    output.append("Total Words: ").append(words).append("\n");
    output.append("Total Characters: ").append(characters).append("\n\n");

    output.append("MOST FREQUENT WORDS\n");
    output.append("==============================\n");

    frequency.entrySet().stream()
        .sorted((a, b) -> {
            int comparison = b.getValue().compareTo(a.getValue());
            return comparison != 0
                ? comparison
                : a.getKey().compareTo(b.getKey());
        })
        .limit(10)
        .forEach(entry -> output.append(
            entry.getKey() + " : " + entry.getValue() + " times\n"
        ));

    if (frequency.isEmpty()) {
        output.append("No words found.\n");
    }

    resultArea.setText(output.toString());
    fileLabel.setText("Selected File: " + file.getName());
}

public static void main(String[] args) {

    SwingUtilities.invokeLater(() -> {
        TextAnalyzer app = new TextAnalyzer();
        app.setVisible(true);
    });
}

}
