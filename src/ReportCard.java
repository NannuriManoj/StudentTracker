import java.util.ArrayList;
import java.util.Collections;

public class ReportCard {
    private Student student;

    public ReportCard(Student student) {
        this.student = student;
    }

    public void generate(){
        ArrayList<CourseGrade> grades = student.getCourseGrades();
        Collections.sort(grades);
        for(CourseGrade grade: grades){
            String courseName = grade.getCourseName();
            double marks = grade.getMarks();
            String gradeLetter = student.getGradeCalculator().calculateGrade(marks);
            System.out.println("Course name is "+ courseName + " with marks of "+ marks + " with the grade of "+ gradeLetter);
        }
    }
}
