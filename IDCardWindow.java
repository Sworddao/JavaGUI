import javax.swing.*;

public class IDCardWindow extends JFrame{
    
    public IDCardWindow(Student student){
        setTitle("Student ID Card");
        setSize(400,300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        
        JLabel label = new JLabel(student.getHTMLText(), SwingConstants.CENTER);
        add(label);
        setVisible(true);
    }
}