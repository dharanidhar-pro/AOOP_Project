package case3;

/** Application service depends on the narrow Registerable role. */
public final class CourseRegistrationService {
    public void register(Registerable course, String studentId) {
        if (course == null) throw new IllegalArgumentException("Course role required");
        course.registerStudent(studentId);
    }
}
