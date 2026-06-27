import java.util.ArrayList;
import java.util.Collections;

public class ReportCard {
    private Student student;

    public ReportCard(Student student) {
        this.student = student;
    }

    public void generate(){
        student.getCourseGrades().stream().sorted().map(courseGrade -> "Course name is " + courseGrade.getCourseName() +
                " with marks of " + courseGrade.getMarks() +
                " with the grade of " +
                student.getGradeCalculator()
                        .calculateGrade(courseGrade.getMarks()))
                .forEach(System.out::println);
    }
}
