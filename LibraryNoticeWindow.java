import javax.swing.*;

public class LibraryNoticeWindow{
    public static void main(String[] args){

        JFrame frame = new JFrame();
        frame.setTitle("Library Notice");
        frame.setSize(400,300);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        JLabel label = new JLabel("Library Opens at 7:00 AM", SwingConstants.CENTER);

        frame.add(label);
        frame.setVisible(true);
    }
}