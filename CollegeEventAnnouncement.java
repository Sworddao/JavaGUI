import javax.swing.*;
import java.awt.*;

public class CollegeEventAnnouncement extends JFrame{

    public CollegeEventAnnouncement(){

        setTitle("College Event Announcement!!");
        setSize(400,300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);   
        setResizable(false);           

        JPanel panel = new JPanel();
        panel.setBackground(Color.BLUE);
        panel.setLayout(new BorderLayout());

        JLabel label = new JLabel("Welcome to Orientation Day", SwingConstants.CENTER);
        add(label);

        panel.add(label, BorderLayout.CENTER);
        add(panel);
    }

    public static void main(String[] args){
        SwingUtilities.invokeLater(() -> {
                    new CollegeEventAnnouncement().setVisible(true);
            });
    }
}