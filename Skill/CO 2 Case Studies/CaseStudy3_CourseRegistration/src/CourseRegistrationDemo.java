package case3;

public final class CourseRegistrationDemo {
    public static void main(String[] args) {
        Course regular = new RegularCourse("CS201", "Java Programming", 4);
        Course lab = new LabCourse("CS202L", "Java Lab", 2);
        Course elective = new ElectiveCourse("AI301", "Applied AI", 3);
        Course research = new ResearchCourse("RS401", "Research Project", 6);

        System.out.println("Available course categories:");
        System.out.println(regular);
        System.out.println(lab);
        System.out.println(elective);
        System.out.println(research);

        CourseContractTest.main(args);
    }
}
