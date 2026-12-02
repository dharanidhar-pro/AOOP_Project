package case3;

public final class ElectiveCourse extends Course implements Registerable {
    private final CourseSupport support = new CourseSupport();

    public ElectiveCourse(String code, String title, int credits) { super(code, title, credits); }
    public void registerStudent(String id) { support.register(id); }
    public int getRegisteredCount() { return support.count(); }
}
