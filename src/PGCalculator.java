public class PGCalculator implements GradeCalculator{
    @Override
    public String calculateGrade(double marks) {
        if (marks >= 85) return "A";
        if (marks >= 70) return "B";
        if (marks >= 60) return "C";
        return "F";
    }
}
