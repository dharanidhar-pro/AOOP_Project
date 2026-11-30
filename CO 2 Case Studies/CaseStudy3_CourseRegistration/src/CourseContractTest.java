package case3;

public final class CourseContractTest {
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    public static void main(String[] args) {
        CourseRegistrationService service = new CourseRegistrationService();
        RegularCourse regular = new RegularCourse("CS201", "Java Programming", 4);
        LabCourse lab = new LabCourse("CS202L", "Java Lab", 2);
        ElectiveCourse elective = new ElectiveCourse("AI301", "Applied AI", 3);
        ResearchCourse research = new ResearchCourse("RS401", "Research Project", 6);

        service.register(regular, "STU01");
        service.register(lab, "STU01");
        service.register(elective, "STU01");
        research.markPrerequisiteCompleted("STU01");
        service.register(research, "STU01");

        regular.submitAssessment("STU01", 88);
        lab.submitAssessment("STU01", 92);
        research.submitAssessment("STU01", 95);

        check(regular.getMarks("STU01") == 88, "regular assessment failed");
        check(lab.getMarks("STU01") == 92, "lab assessment failed");
        check(research.getMarks("STU01") == 95, "research assessment failed");
        check(elective.getRegisteredCount() == 1, "elective registration failed");
        System.out.println("All course role contract tests passed.");
    }
}
