import java.awt.*;
import java.awt.event.*;

public class PalindromeApp extends Frame implements ActionListener {

    TextField txtInput;
    Label lblResult;
    Button btnCheck, btnClear;

    PalindromeApp() {

        setTitle("Palindrome Checker");
        setSize(400, 250);
        setLayout(new FlowLayout());

        add(new Label("Enter Text:"));

        txtInput = new TextField(20);
        add(txtInput);

        btnCheck = new Button("Check");
        btnClear = new Button("Clear");

        add(btnCheck);
        add(btnClear);

        lblResult = new Label("");
        add(lblResult);

        btnCheck.addActionListener(this);
        btnClear.addActionListener(this);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
                System.exit(0);
            }
        });

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnCheck) {
            String input = txtInput.getText();
            String reversed = new StringBuilder(input).reverse().toString();

            if (input.equalsIgnoreCase(reversed))
                lblResult.setText("It is a Palindrome!");
            else
                lblResult.setText("Not a Palindrome!");
        }

        if (e.getSource() == btnClear) {
            txtInput.setText("");
            lblResult.setText("");
        }
    }

    public static void main(String[] args) {
        new PalindromeApp();
    }
}
