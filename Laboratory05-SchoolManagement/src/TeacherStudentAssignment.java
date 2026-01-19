class Person {
    String name;
    int age;
    String gender;

    Person(String name, int age, String gender) {
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
    }
}

class Student extends Person {
    String studentId;

    Student(String name, int age, String gender, String studentId) {
        super(name, age, gender);
        this.studentId = studentId;
    }

    void displayStudent() {
        System.out.println("--- Student Information ---");
        displayInfo();
        System.out.println("Student ID: " + studentId);
        System.out.println();
    }
}

class Teacher extends Person {
    String department;
    Course[] courses;

    Teacher(String name, int age, String gender, String department, Course[] courses) {
        super(name, age, gender);
        this.department = department;
        this.courses = courses;
    }

    void displayTeacher() {
        System.out.println("--- Teacher Information ---");
        displayInfo();
        System.out.println("Department: " + department);
        System.out.println("Courses Handled:");
        for (Course course : courses) {
            course.displayCourse();
        }
    }
}

class Course {
    String courseCode;
    String courseName;

    Course(String courseCode, String courseName) {
        this.courseCode = courseCode;
        this.courseName = courseName;
    }

    void displayCourse() {
        System.out.println("   "+ courseCode+ " - " + courseName);
    }
}

public class TeacherStudentAssignment {
    public static void main(String[] args) {
        //instantiate a student
        Student s1 = new Student("Ana Santos", 19, "Female", "S1023");
        s1.displayStudent();

        //instantiating Courses
        Course c1 = new Course("CS101", "Programming Fundamentals");
        Course c2 = new Course("CS102", "Object-Oriented Programming");

        //instantiate a Teacher
        Course[] teacherCourses = { c1, c2 };
        Teacher t1 = new Teacher("Mr. Dela Cruz", 45, "Male", "Computer Studies", teacherCourses);
        t1.displayTeacher();
    }
}