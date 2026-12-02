package case3;

/** Role for courses that allow a student to register. */
public interface Registerable {
    void registerStudent(String studentId);
    int getRegisteredCount();
}
