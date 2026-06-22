public class Main {
    public static void main(String[] args) {
        Tracker tracker = new Tracker();

        Student student1 = new Student("Manoj",07, new PGCalculator());
        Student student2 = new Student("Raju", 10, new UGCalculator());

        student1.addCourseGrade(new CourseGrade("Maths", 96.5));
        student1.addCourseGrade(new CourseGrade("Physics", 72.0));
        student1.addCourseGrade(new CourseGrade("Chemistry", 88.0));

        student2.addCourseGrade(new CourseGrade("English", 84.0));
        student2.addCourseGrade(new CourseGrade("History", 91.5));
        student2.addCourseGrade(new CourseGrade("Biology", 63.0));

        tracker.addStudent(student1);
        tracker.addStudent(student2);

        Student found = tracker.findByName("Manoj");
        if (found != null){
            System.out.println("Found "+ found.getName());
        }

        tracker.findByRollNo(07);
        Student foundByRoll = tracker.findByRollNo(10);
        if (foundByRoll != null) {
            System.out.println("Found: " + foundByRoll.getName());
        }

        tracker.findByRollNo(10);
        tracker.findByName("raju");

        ReportCard report1 = new ReportCard(student1);
        report1.generate();

        ReportCard report2 = new ReportCard(student2);
        report2.generate();
    }
}