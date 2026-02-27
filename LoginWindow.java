import javax.swing.*;
import java.awt.*;

public class LoginWindow extends JFrame{

    public LoginWindow(){
        setTitle("Login");
        setSize(400,300);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel userNameLabel = new JLabel("Enter Username:");
        userNameLabel.setBounds(100,50,200,30);
        add(userNameLabel);

        JTextField userNameTextField = new JTextField();
        userNameTextField.setBounds(100,80,200,30);
        add(userNameTextField);

        JButton loginButton = new JButton("Login");
        loginButton.setBounds(100,150,100,40);
        loginButton.setBackground(Color.GREEN);
        add(loginButton);
    }

    public static void main(String[] args){
        SwingUtilities.invokeLater(() -> {
                    new LoginWindow().setVisible(true);
            });
    }
}