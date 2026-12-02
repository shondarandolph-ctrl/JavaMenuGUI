
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;


public class JavaMenuGUI extends JFrame {

private JTextArea textArea;

private Random random = new Random();
private Color greenColor = new Color(
    random.nextInt(100),
    150 + random.nextInt(106),
    random.nextInt(100)
);

public JavaMenuGUI() {
    setTitle("Java Menu GUI Application");
    setSize(500, 350);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLocationRelativeTo(null);

textArea = new JTextArea();
textArea.setEditable(false);
textArea.setFont(new Font("Arial", Font.PLAIN, 16));

add(new JScrollPane(textArea));

JMenuBar menuBar = new JMenuBar();
JMenu menu = new JMenu("Options");

menuBar.add(menu);
setJMenuBar(menuBar);

JMenuItem dateTimeItem = new JMenuItem("Date and Time");
JMenuItem saveItem = new JMenuItem("Save to File");
JMenuItem colorItem = new JMenuItem("Change Color");
JMenuItem exitItem = new JMenuItem("Exit");

menu.add(dateTimeItem);
menu.add(saveItem);
menu.add(colorItem);
menu.add(exitItem);

dateTimeItem.addActionListener(e -> {
    LocalDateTime now = LocalDateTime.now();

    DateTimeFormatter formatter =
        DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm:ss a");

    textArea.setText("Current Date and Time: "
        + now.format(formatter));
});

saveItem.addActionListener(e -> {
    try {
        FileWriter writer = new FileWriter("log.txt");
        writer.write(textArea.getText());
        writer.close();

        JOptionPane.showMessageDialog(this,
            "Text saved successfully to log.txt!");
    } catch (IOException ex) {
        JOptionPane.showMessageDialog(this,
            "Error saving file: " + ex.getMessage());
    }
});


colorItem.addActionListener(e -> {
    getContentPane().setBackground(greenColor);
    textArea.setBackground(greenColor);

    String colorCode = String.format("#%02X%02X%02X",
        greenColor.getRed(),
        greenColor.getGreen(),
        greenColor.getBlue());

    colorItem.setText("Green Color: " + colorCode);
});


exitItem.addActionListener(e -> {
    System.exit(0);
});

}

public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> {
        JavaMenuGUI app = new JavaMenuGUI();
        app.setVisible(true);
    });
}

}
