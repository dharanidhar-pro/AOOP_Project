package case3;

public abstract sealed class Course
        permits RegularCourse, LabCourse, ElectiveCourse, ResearchCourse {
    private final String courseCode;
    private final String title;
    private final int credits;

    protected Course(String courseCode, String title, int credits) {
        if (courseCode == null || courseCode.isBlank()
                || title == null || title.isBlank() || credits <= 0) {
            throw new IllegalArgumentException("Invalid course details");
        }
        this.courseCode = courseCode;
        this.title = title;
        this.credits = credits;
    }

    public final String getCourseCode() { return courseCode; }
    public final String getTitle() { return title; }
    public final int getCredits() { return credits; }

    @Override
    public String toString() {
        return courseCode + " - " + title + " (" + credits + " credits)";
    }
}
