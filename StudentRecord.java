package com.taskTwo;

import java.util.ArrayList;

import java.util.Scanner;

// POJO / Model class
class StudentRecord {
    private int id;
    private String name;
    private double marks;

    public StudentRecord(int id, String name, double marks) {     // <--- Constructor name fixed
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    // Getters & setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getMarks() { return marks; }
    public void setMarks(double marks) { this.marks = marks; }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Marks: " + marks;
    }




    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<StudentRecord> list = new ArrayList<>();     // <--- Changed Student to StudentRecord

        while (true) {
            System.out.println("\n---- MENU ----");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1: // Add
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    System.out.print("Enter Name: ");
                    String name = sc.next();
                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();

                    list.add(new StudentRecord(id, name, marks));
                    System.out.println("Student added successfully!");
                    break;

                case 2: // View
                    System.out.println("\n--- Student List ---");
                    for (StudentRecord s : list) {
                        System.out.println(s);
                    }
                    break;

                case 3: // Update
                    System.out.print("Enter ID to update: ");
                    int upId = sc.nextInt();
                    boolean foundUpdate = false;
                    for (StudentRecord s : list) {
                        if (s.getId() == upId) {
                            System.out.print("Enter new name: ");
                            s.setName(sc.next());
                            System.out.print("Enter new marks: ");
                            s.setMarks(sc.nextDouble());
                            System.out.println("Student updated!");
                            foundUpdate = true;
                            break;
                        }
                    }
                    if (!foundUpdate) {
                        System.out.println("Student not found!");
                    }
                    break;

                case 4: // Delete
                    System.out.print("Enter ID to delete: ");
                    int delId = sc.nextInt();
                    boolean foundDelete = false;
                    for (StudentRecord s : list) {
                        if (s.getId() == delId) {
                            list.remove(s);
                            System.out.println("Student deleted!");
                            foundDelete = true;
                            break;
                        }
                    }
                    if (!foundDelete) {
                        System.out.println("Student not found!");
                    }
                    break;

                case 5:
                    System.out.println("Exiting program...");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
    }
