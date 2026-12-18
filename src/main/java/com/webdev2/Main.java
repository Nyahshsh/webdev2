
package com.webdev2;

import java.util.List;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {

        Roster roster = new Roster();

        // Task 3: Add six students
        roster.addStudent(new Student("John", 20, "BSIT"));
        roster.addStudent(new Student("Maria", 19, "BSIT"));
        roster.addStudent(new Student("Peter", 17, "BSCS"));
        roster.addStudent(new Student("Anna", 21, "BSIT"));
        roster.addStudent(new Student("Mark", 16, "BSCS"));
        roster.addStudent(new Student("Sarah", 18, "BSIT"));

        // Task 4: Handle invalid student age
        System.out.println("TESTING INVALID AGE:");

        try {
            Student invalidStudent =
                new Student("David", -5, "BSIT");

            roster.addStudent(invalidStudent);

        } catch (InvalidAgeException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("Program continues running.");
        System.out.println();

        // Print all students
        System.out.println("STUDENT ROSTER:");

        for (Student student : roster.getStudents()) {
            System.out.println(student);
        }

        // Task 5: Stream-Based Roster Report
        System.out.println();
        System.out.println("STUDENTS AGED 18 AND ABOVE:");

        List<String> qualifiedStudents = roster.getStudents()
            .stream()
            .filter(student -> student.getAge() >= 18)
            .map(Student::getName)
            .collect(Collectors.toList());

        qualifiedStudents.forEach(System.out::println);

        System.out.println("Total qualified students: "
                + qualifiedStudents.size());
    }
}
