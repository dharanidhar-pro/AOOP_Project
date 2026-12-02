package case3;

import java.util.HashSet;
import java.util.Set;

public final class ResearchCourse extends Course
        implements Registerable, Assessable, PrerequisiteCheckable {
    private final CourseSupport support = new CourseSupport();
    private final Set<String> studentsWithPrerequisite = new HashSet<>();

    public ResearchCourse(String code, String title, int credits) { super(code, title, credits); }

    public void markPrerequisiteCompleted(String studentId) {
        if (studentId == null || studentId.isBlank()) throw new IllegalArgumentException("Student ID required");
        studentsWithPrerequisite.add(studentId);
    }

    public boolean hasMetPrerequisite(String studentId) {
        return studentsWithPrerequisite.contains(studentId);
    }

    public void registerStudent(String id) {
        if (!hasMetPrerequisite(id)) throw new IllegalStateException("Research prerequisite not completed");
        support.register(id);
    }

    public int getRegisteredCount() { return support.count(); }
    public void submitAssessment(String id, int marks) { support.submit(id, marks); }
    public int getMarks(String id) { return support.marks(id); }
}
