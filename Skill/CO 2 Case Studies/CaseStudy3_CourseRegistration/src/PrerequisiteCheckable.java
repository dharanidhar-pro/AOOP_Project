package case3;

/** Role for courses that require a prerequisite course to be completed. */
public interface PrerequisiteCheckable {
    boolean hasMetPrerequisite(String studentId);
}
