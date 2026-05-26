import javax.swing.*;
import java.awt.event.*;

public class LoginPage {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Stadium Food Court Login");

        JLabel title = new JLabel("Stadium Food Court");
        title.setBounds(100, 30, 250, 30);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 80, 100, 30);

        JTextField username = new JTextField();
        username.setBounds(150, 80, 150, 30);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 130, 100, 30);

        JPasswordField password = new JPasswordField();
        password.setBounds(150, 130, 150, 30);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(120, 190, 100, 30);

        frame.add(title);
        frame.add(userLabel);
        frame.add(username);
        frame.add(passLabel);
        frame.add(password);
        frame.add(loginBtn);

        frame.setSize(400, 350);
        frame.setLayout(null);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        loginBtn.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                String user = username.getText();
                String pass = new String(password.getPassword());

                if(user.equals("admin") && pass.equals("1234")) {

                    JOptionPane.showMessageDialog(frame,
                            "Login Successful");

                    frame.dispose();

                    new Dashboard();

                } else {

                    JOptionPane.showMessageDialog(frame,
                            "Invalid Login");
                }
            }
        });
    }
}