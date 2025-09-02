import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.nio.file.Files;
import javax.swing.*;

public class FileSizeCalculator extends JFrame implements ActionListener {
    private JButton selectButton, clearButton, saveButton;
    private JTextArea resultArea;

    public FileSizeCalculator() {
       
        setTitle("File Size & Word Counter");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel buttonPanel = new JPanel();
        selectButton = new JButton("Choose File");
        clearButton = new JButton("Clear");
        saveButton = new JButton("Save Results");

        selectButton.addActionListener(this);
        clearButton.addActionListener(this);
        saveButton.addActionListener(this);

        buttonPanel.add(selectButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(saveButton);


        resultArea = new JTextArea();
        resultArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(resultArea);

  
        add(buttonPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == selectButton) {
            JFileChooser fileChooser = new JFileChooser();
            int option = fileChooser.showOpenDialog(this);

            if (option == JFileChooser.APPROVE_OPTION) {
                File file = fileChooser.getSelectedFile();
                displayFileStats(file);
            }
        } 
        else if (e.getSource() == clearButton) {
            resultArea.setText(""); 
        }
        else if (e.getSource() == saveButton) {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Save Results");
            int option = fileChooser.showSaveDialog(this);

            if (option == JFileChooser.APPROVE_OPTION) {
                File saveFile = fileChooser.getSelectedFile();
                try (FileWriter writer = new FileWriter(saveFile)) {
                    writer.write(resultArea.getText());
                    JOptionPane.showMessageDialog(this, "Results saved!");
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(this, "Error saving file.");
                }
            }
        }
    }

    private void displayFileStats(File file) {
        try {
            String content = new String(Files.readAllBytes(file.toPath()));
            String[] words = content.trim().split("\\s+");
            int wordCount = words.length;
            int charCount = content.length();

            String longestWord = "";
            for (String w : words) {
                if (w.length() > longestWord.length()) {
                    longestWord = w;
                }
            }

            double avgWordLength = wordCount > 0 ? (double) charCount / wordCount : 0;

            resultArea.setText("File: " + file.getName() + "\n");
            resultArea.append("Size: " + file.length() / 1024 + " KB\n");
            resultArea.append("Words: " + wordCount + "\n");
            resultArea.append("Characters: " + charCount + "\n");
            resultArea.append("Longest Word: " + longestWord + "\n");
            resultArea.append("Average Word Length: " + String.format("%.2f", avgWordLength));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error reading file.");
        }
    }

    public static void main(String[] args) {
        new FileSizeCalculator();
    }
}
