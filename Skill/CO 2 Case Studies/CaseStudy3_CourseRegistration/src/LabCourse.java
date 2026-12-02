package case3;

public final class LabCourse extends Course implements Registerable, Assessable {
    private final CourseSupport support = new CourseSupport();

    public LabCourse(String code, String title, int credits) { super(code, title, credits); }
    public void registerStudent(String id) { support.register(id); }
    public int getRegisteredCount() { return support.count(); }
    public void submitAssessment(String id, int marks) { support.submit(id, marks); }
    public int getMarks(String id) { return support.marks(id); }
}
