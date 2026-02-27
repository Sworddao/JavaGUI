import javax.swing.*;

public class LibraryNoticeWindow extends JFrame{

    public LibraryNoticeWindow(){
        setTitle("Library Notice");
        setSize(400,300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel label = new JLabel("Library Opens at 7:00 AM", SwingConstants.CENTER);
        add(label);
    }

    public static void main(String[] args){
        SwingUtilities.invokeLater(() -> {
                    new LibraryNoticeWindow().setVisible(true);
            });
    }
}