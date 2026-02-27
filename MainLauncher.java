import javax.swing.*;

public class MainLauncher{
    public static void main(String[] args){

        SwingUtilities.invokeLater(() -> {
                    Student student1 = new Student("S101", "Sai Pudasaini", "Programming");
                    Student student2 = new Student("S102", "Ing Limbu", "Networking");

                    new IDCardWindow(student1);
                    new IDCardWindow(student2);
            });
    }
}