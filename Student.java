public class Student{

    private String studentID;
    private String name;
    private String course;

    public Student(String studentID, String name, String course){
        this.studentID = studentID;
        this.name = name;
        this.course = course;
    }

    public String getStudentID(){
        return studentID;
    }

    public String getName(){
        return name;
    }

    public String getCourse(){
        return course;
    }

    public String getHTMLText(){
        return "<html>"
        + "<h2>ID: " + getStudentID() + "</h2>"
        + "<h3>Name: " + getName() + "</h3>"
        + "<h3>Course: " + getCourse() + "</h3>"
        + "</html>";
    }
}
