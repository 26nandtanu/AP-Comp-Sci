
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/*♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪

    File: ConvertFrame.java
    Date: Apr 2, 2025
 Purpose: 
  Author: Tanushka Nandanapalli

♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪*/

public class ConvertFrame extends JFrame {
    private JTextField binaryField, decimalField, hexField;
    
    public ConvertFrame() {
        setTitle("Number Converter");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 2, 5, 5));

        JLabel binaryLabel = new JLabel("Binary:");
        JLabel decimalLabel = new JLabel("Decimal:");
        JLabel hexLabel = new JLabel("Hexadecimal:");

        binaryField = new JTextField();
        decimalField = new JTextField();
        hexField = new JTextField();

        JButton clearButton = new JButton("Clear");

        // Listeners for automatic conversion
        binaryField.addActionListener(new ConvertListener("binary"));
        decimalField.addActionListener(new ConvertListener("decimal"));
        hexField.addActionListener(new ConvertListener("hex"));

        clearButton.addActionListener(e -> {
            binaryField.setText("");
            decimalField.setText("");
            hexField.setText("");
        });

        add(binaryLabel);
        add(binaryField);
        add(decimalLabel);
        add(decimalField);
        add(hexLabel);
        add(hexField);
        add(clearButton);

        setVisible(true);
    }

    private class ConvertListener implements ActionListener {
        private String type;

        public ConvertListener(String type) {
            this.type = type;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                String input = ((JTextField) e.getSource()).getText().trim();
                if (!input.isEmpty()) {
                    String[] convertedValues = ConvertLogic.convert(input, type);
                    binaryField.setText(convertedValues[0]);
                    decimalField.setText(convertedValues[1]);
                    hexField.setText(convertedValues[2]);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Invalid input format!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ConvertFrame::new);
    }
}
