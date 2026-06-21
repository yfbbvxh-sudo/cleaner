import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;

public class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Cleaner pc by Jarik");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(43, 43, 43));
        panel.setLayout(new BorderLayout(10, 10));

        JTextArea logArea = new JTextArea();
        logArea.setBackground(new Color(43, 43, 43));
        logArea.setForeground(new Color(255, 255, 255));
        logArea.setFont(new Font("Consolas", Font.PLAIN, 12));

        JScrollPane scrollPane = new JScrollPane(logArea);
        panel.add(scrollPane, BorderLayout.CENTER);

        JButton cleanButton = new JButton("Clean");
        cleanButton.setFont(new Font("Arial", Font.PLAIN, 14));
        cleanButton.setBackground(new Color(255, 255, 255));
        cleanButton.setForeground(new Color(0, 0, 0));
        cleanButton.setFocusPainted(false);
        panel.add(cleanButton, BorderLayout.SOUTH);

        frame.add(panel);
        frame.setVisible(true);

        cleanButton.addActionListener(e -> {
            targetClean(logArea);
        });
    }

    public static void deleteFolder(File folder, JTextArea log) {
        File[] files = folder.listFiles();
        if (files != null) {
            for (File file : files) {
                if (file.isDirectory()) {
                    deleteFolder(file, log);
                }
                if (file.delete()) {
                    log.append("delete: " + file.getName() + "\n");
                } else {
                    log.append("error: " + file.getName() + "\n");
                }
            }
        }
    }
    public static void targetClean(JTextArea log) {
        String tempPath = System.getProperty("java.io.tmpdir");
        File tempFolder = new File(tempPath);
        log.append("clean: " + tempPath + "\n");
        deleteFolder(tempFolder, log);
        log.append("cleaned: " + tempPath + "\n");
    }
}