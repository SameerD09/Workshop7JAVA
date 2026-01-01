package TASK1;

import java.util.ArrayList;

public class TASK1 {
    public static void main(String[] args) {

        System.out.println("Student Management System");

        // Store students (simple list)
        ArrayList<Student> students = new ArrayList<>();

        // Add student records (basic functionality)
        students.add(new Student("Ram", 20, new int[]{80, 75, 90}));
        students.add(new Student("Sita", 19, new int[]{88, 92, 85}));
        students.add(new Student("Hari", 21, new int[]{70, 65, 78}));

        // Display student records
        System.out.println("\n--- Student Records ---");
        for (Student s : students) {
            System.out.println(s);
        }

        // Calculate average grades
        GradeCalculator calc = new GradeCalculator();

        System.out.println("\n--- Average Grades ---");
        for (Student s : students) {
            double avg = calc.calculateAverage(s.getGrades());
            System.out.println(s.getName() + " average = " + avg);
        }
    }
}