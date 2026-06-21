public class CourseGrade implements Comparable<CourseGrade>{
    private final String courseName;
    private final double marks;

    public CourseGrade(String courseName, double marks) {
        this.courseName = courseName;
        this.marks = marks;
    }

    public String getCourseName() {
        return courseName;
    }

    public double getMarks() {
        return marks;
    }

    @Override
    public String toString() {
        return "CourseGrade{" +
                "courseName='" + courseName + '\'' +
                ", marks=" + marks +
                '}';
    }

    @Override
    public int compareTo(CourseGrade o) {
        return Double.compare(this.marks,o.marks);
    }
}
