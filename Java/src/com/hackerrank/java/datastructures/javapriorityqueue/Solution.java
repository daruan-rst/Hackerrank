package com.hackerrank.java.datastructures.javapriorityqueue;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.PriorityQueue;

/*
 * Create the Student and Priorities classes here.
 */

//FIXME: Debug and find the error later

class Student {

    private String name;

    private double cgpa;

    private int id;

    public Student(String name, double cgpa, int id) {
        this.name = name;
        this.id = id;
        this.cgpa = cgpa;
    }

    public int getId() {
        return id;
    }

    public double getCgpa() {
        return cgpa;
    }

    public String getName() {
        return name;
    }
}

class Priorities {

    Comparator<Student> studentComparator = Comparator
            .comparingDouble(Student::getCgpa).reversed()
            .thenComparing(Student::getName)
            .thenComparing(Student::getId);

    public List<Student> getStudents(List<String> eventsStudent) {
        PriorityQueue<Student> students =
                new PriorityQueue<>(studentComparator);

        for (String event : eventsStudent) {
            String eventType = event.split(" ")[0];

            if (eventType.equals("ENTER")) {
                students.add(
                        new Student(
                                event.split(" ")[1],
                                Double.valueOf(event.split(" ")[2]),
                                Integer.valueOf(event.split(" ")[3]))
                );

            } else if (eventType.equals("SERVED")) {
                students.poll();
            }
        }

        List<Student> remainingStudents = new ArrayList<>();

        while (!students.isEmpty()) {
            remainingStudents.add(students.poll());
        }

        return remainingStudents;
    }
}


public class Solution {
    private final static Scanner scan = new Scanner(System.in);
    private final static Priorities priorities = new Priorities();

    public static void main(String[] args) {
        int totalEvents = Integer.parseInt(scan.nextLine());
        List<String> events = new ArrayList<>();

        while (totalEvents-- != 0) {
            String event = scan.nextLine();
            events.add(event);
        }

        List<Student> students = priorities.getStudents(events);

        if (students.isEmpty()) {
            System.out.println("EMPTY");
        } else {
            for (Student st: students) {
                System.out.println(st.getName());
            }
        }
    }
}
