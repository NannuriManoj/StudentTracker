import java.util.ArrayList;

public class Tracker {
    ArrayList<Student> students;

    public Tracker() {
        this.students = new ArrayList<>();
    }

    public void addStudent(Student student){
        students.add(student);
    }
    public Student findByName(String name){
        for (Student s: students){
            if (s.getName().equals(name)){
                return s;
            }
        }
        return null;
    }
    public Student findByRollNo(int rollNo){
        for (Student s: students){
            if (s.getRollNo() == rollNo){
                return s;
            }
        }
        return null;
    }
}
