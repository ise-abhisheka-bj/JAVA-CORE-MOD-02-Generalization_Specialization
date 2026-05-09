package com.jsp.Mod2.SpeGenRelationships;


/**
 * Topic: Generalization and Specialization
 * Real-World Example: BIET Institute Members
 */

// --- GENERALIZATION ---
// This superclass contains features common to all members
class BIETMember {
    String name;
    String id;

    public BIETMember(String name, String id) {
        this.name = name;
        this.id = id;
    }

    void displayBaseInfo() {
        System.out.println("Name: " + name + " | ID: " + id);
    }
}

// --- SPECIALIZATION ---
// This subclass adds features specific only to Students
class Student extends BIETMember {
    String branch;

    public Student(String name, String id, String branch) {
        super(name, id); // Inheriting general features
        this.branch = branch;
    }

    void displayStudentDetails() {
        displayBaseInfo();
        System.out.println("Role: Student | Branch: " + branch);
        System.out.println("------------------------------------");
    }
}

// Another SPECIALIZATION for Professors
class Professor extends BIETMember {
    String subject;

    public Professor(String name, String id, String subject) {
        super(name, id); // Inheriting general features
        this.subject = subject;
    }

    void displayProfessorDetails() {
        displayBaseInfo();
        System.out.println("Role: Professor | Subject: " + subject);
        System.out.println("------------------------------------");
    }
}

public class GenSpecPractice {
    public static void main(String[] args) {
        // Specializing members for BIET
        Student s = new Student("Abhisheka", "BIET101", "ISE");
        Professor p = new Professor("Dr. Rao", "BIET_PROF_01", "Java Programming");

        System.out.println("--- Institute Records ---");
        s.displayStudentDetails();
        p.displayProfessorDetails();
    }
}