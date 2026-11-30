package case3;

/** Role for courses that accept and record assessments. */
public interface Assessable {
    void submitAssessment(String studentId, int marks);
    int getMarks(String studentId);
}
