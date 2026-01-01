package TASK1;

import java.util.Arrays;

public class Student {
    private String name;
    private int age;
    private int[] grades;

    public Student(String name, int age, int[] grades) {
        this.name = name;
        this.age = age;
        this.grades = grades;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int[] getGrades() {
        return grades;
    }

    @Override
    public String toString() {
        return "Student{name='" + name + "', age=" + age + ", grades=" + Arrays.toString(grades) + "}";
    }
}