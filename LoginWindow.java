import javax.swing.*;
import java.awt.*;

public class LoginWindow{
    public static void main(String[] args){
        
        JFrame frame = new JFrame();
        frame.setTitle("Login");
        frame.setSize(400,300);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        
        JLabel userNameLabel = new JLabel("Enter Username:");
        userNameLabel.setBounds(100,50,200,30);
        frame.add(userNameLabel);
        
        JTextField userNameField = new JTextField();
        userNameField.setBounds(100,80,200,30);
        frame.add(userNameField);
        
        JButton loginButton = new JButton("Login");
        loginButton.setBounds(150,150,100,40);
        loginButton.setBackground(Color.GREEN);
        frame.add(loginButton);
        frame.setVisible(true);
    }
}