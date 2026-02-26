import javax.swing.*;

public class StudentProfileViewer extends JFrame{

    public StudentProfileViewer(){

        setTitle("Student Profile");
        setSize(400,300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    public static void main(String[] args){

        SwingUtilities.invokeLater(new Runnable(){
                public void run(){
                    StudentProfileViewer window = new StudentProfileViewer();
                    window.setVisible(true);
                }
            });
    }
}