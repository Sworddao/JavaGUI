import javax.swing.*;

public class IDCardPreview extends JFrame{

    public IDCardPreview(){

        setTitle("Student ID Card");
        setSize(400,300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel label = new JLabel(
                "<html>"
                + "<h2>Name: Shishir Mishra</h2>"
                + "<h3>Module: Programming</h3>"
                + "<h3>College: Islington College</h3>"
                + "</html>", 
                SwingConstants.CENTER
            );
        add(label);
    }

    public static void main(String[] args){
        SwingUtilities.invokeLater(() -> {
                    new IDCardPreview().setVisible(true);
            });
    }
}