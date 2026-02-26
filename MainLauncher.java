import javax.swing.*;

public class MainLauncher{
    public static void main(String[] args){
        
        SwingUtilities.invokeLater(new Runnable(){
            public void run(){
                
                Student student1 = new Student("S101", "Shishir Mishra", "Programming");
                Student student2 = new Student("S102", "Aarav Sharma", "Networking");
                
                new IDCardWindow(student1);
                new IDCardWindow(student2);
            }
        });
    }
}