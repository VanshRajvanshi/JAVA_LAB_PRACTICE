import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MyGuiApp {
    public static void main(String[] args) {
        JFrame frame = new JFrame("My First Java GUI App");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200);
        frame.setLayout(new FlowLayout());
        JLabel label = new JLabel("Enter your name:");
        JTextField textField = new JTextField(20);
        JButton button = new JButton("Say Hello");
        JLabel outputLabel = new JLabel("");
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String name = textField.getText();
                if (name.isEmpty()) {
                    outputLabel.setText("Please enter your name!");
                } else {
                    outputLabel.setText("Hello, " + name + "!");
                }
            }
        });
        frame.add(label);
        frame.add(textField);
        frame.add(button);
        frame.add(outputLabel);
        frame.setVisible(true);
    }
}
