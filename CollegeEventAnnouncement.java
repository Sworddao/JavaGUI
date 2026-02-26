import javax.swing.*;
import java.awt.*;

public class CollegeEventAnnouncement{
    public static void main(String[] args){
        
        JFrame frame = new JFrame();
        frame.setTitle("Announcement!!");
        frame.setSize(400,300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setBackground(Color.CYAN);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        
        JLabel label = new JLabel("Welcome to Orientation Day", SwingConstants.CENTER);
        
        frame.add(label);
        frame.setVisible(true);
    }
}