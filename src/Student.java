import java.util.ArrayList;

public class Student{
    private final String name;
    private final int rollNo;
    private ArrayList<CourseGrade> courseGrades;
    private GradeCalculator gradeCalculator;

    public Student(String name, int rollNo, GradeCalculator gradeCalculator) {
        this.name = name;
        this.rollNo = rollNo;
        this.courseGrades = new ArrayList<>();
        this.gradeCalculator = gradeCalculator;
    }

    public String getName() {
        return name;
    }

    public int getRollNo() {
        return rollNo;
    }

    public GradeCalculator getGradeCalculator() {
        return gradeCalculator;
    }

    public ArrayList<CourseGrade> getCourseGrades() {
        return new ArrayList<>(courseGrades);
    }

    public void addCourseGrade(CourseGrade courseGrade){
        courseGrades.add(courseGrade);
    }
}
