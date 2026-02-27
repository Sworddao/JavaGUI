import javax.swing.*;

public class StudentProfileViewer extends JFrame{

    public StudentProfileViewer(){

        setTitle("Student Profile");
        setSize(400,300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel label = new JLabel("Opened student profile viewer successfully", SwingConstants.CENTER);
        add(label);        
    }

    public static void main(String[] args){

        SwingUtilities.invokeLater(() -> {
                    new StudentProfileViewer().setVisible(true);
            });
    }
}