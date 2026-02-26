import javax.swing.*;

public class IDCardPreview{
    public static void main(String[] args){

        JFrame frame = new JFrame("Student ID Card");
        frame.setSize(400,250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JLabel label = new JLabel(
                "<html>"
                + "<h2>Name: Shishir Mishra</h2>"
                + "<h3>Module: Programming</h3>"
                + "<h3>College: Islington College</h3>"
                + "</html>", 
                SwingConstants.CENTER
            );

        frame.add(label);
        frame.setVisible(true);

    }
}