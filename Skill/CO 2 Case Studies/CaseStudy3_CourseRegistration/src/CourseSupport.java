package case3;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/** Package-private helper to keep repeated role behaviour consistent. */
final class CourseSupport {
    private final Set<String> students = new HashSet<>();
    private final Map<String, Integer> marks = new java.util.HashMap<>();

    void register(String studentId) {
        if (studentId == null || studentId.isBlank()) throw new IllegalArgumentException("Student ID required");
        students.add(studentId);
    }

    int count() { return students.size(); }

    void submit(String studentId, int mark) {
        if (!students.contains(studentId)) throw new IllegalStateException("Student is not registered");
        if (mark < 0 || mark > 100) throw new IllegalArgumentException("Marks must be 0..100");
        marks.put(studentId, mark);
    }

    int marks(String studentId) {
        if (!marks.containsKey(studentId)) throw new IllegalArgumentException("No marks recorded");
        return marks.get(studentId);
    }
}
