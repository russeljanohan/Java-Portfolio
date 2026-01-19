# Laboratory 5 – School Management System

## Overview
In this laboratory, students will design a **School Management System** in Java that models people and courses within a school.  
The system demonstrates **inheritance, aggregation, and multilevel relationships**.  
`Student` and `Teacher` classes extend a base `Person` class, while each teacher can be associated with one or more `Course` objects, illustrating HAS-A and IS-A relationships.

---

## Goals
- Implement inheritance using the `extends` keyword  
- Differentiate between IS-A and HAS-A relationships  
- Apply constructors and the `super` keyword in multilevel class relationships  
- Demonstrate aggregation by associating teachers with multiple courses  
- Design and test a functional Java application modeling a school scenario

---

## Java Concepts Applied
- Classes and objects  
- Inheritance (IS-A relationship)  
- Aggregation (HAS-A relationship)  
- Constructors and constructor chaining using `super`  
- Methods for displaying student, teacher, and course information  
- Object-oriented design for real-world applications

---

## Project Structure
Laboratory05-SchoolManagement/
├── src/
│ └── TeacherStudentAssignment.java
└── README.m

---


### File Details
- **TeacherStudentAssignment.java** – Contains all class definitions and the main method:  
  - `Person` – Base class with `name`, `age`, `gender` and method `displayInfo()`  
  - `Student` – Extends `Person`, adds `studentId`, and method `displayStudent()`  
  - `Teacher` – Extends `Person`, adds `department`, and method `displayTeacher()`; aggregates `Course` objects  
  - `Course` – Represents a course with `courseCode` and `courseName`, and method `displayCourse()`  
  - Main method demonstrates creating students, teachers, and courses, and displays their information

---

## Instructions to Run
1. Save `TeacherStudentAssignment.java` in the `src` folder.  
2. Open the project in a Java IDE (Eclipse, IntelliJ IDEA, or NetBeans).  
3. Run the program and observe outputs for students, teachers, and their associated courses.

---

## Features
- **Student Management**: Displays student details including name, age, gender, and student ID  
- **Teacher Management**: Shows teacher information, department, and assigned courses  
- **Course Management**: Stores course code and name, and displays details  
- **Inheritance**: Student and Teacher inherit common attributes from Person  
- **Aggregation**: Teachers are associated with multiple courses (HAS-A relationship)  
- **Constructor Usage**: Demonstrates default and parameterized constructors with `super` keyword

---

## Notes
- The system models a simple school environment with proper object-oriented design  
- Demonstrates key concepts of inheritance, aggregation, and constructor chaining  
- Methods are used to cleanly display all relevant information  
- The program is structured to allow easy addition of new students, teachers, or courses
