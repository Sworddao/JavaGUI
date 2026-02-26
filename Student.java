public class Student{

    private String studentID;
    private String name;
    private String course;

    public Student(String studentID, String name, String course){
        this.studentID = studentID;
        this.name = name;
        this.course = course;
    }

    public String getHTMLText(){
        return "<html>"
        + "<h2>ID: " + studentID + "</h2>"
        + "<h3>Name: " + name + "</h3>"
        + "<h3>Course: " + course + "</h3>"
        + "</html>";
    }
}
