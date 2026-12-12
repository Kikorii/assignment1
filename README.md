# Assignment 1: Object-Oriented Student Management System

## A. Project Overview

This project is a small Java console application that manages students and courses.
It contains three classes:

- **Student** – stores information about one student (name, ID, major, GPA, credits).
- **Course** – stores a course name, an instructor and an array of `Student` objects.
- **Main** – the driver program that creates students, updates them, adds them to a course
  and runs calculations on an array of students.

The project uses the main Java topics from the course: data types, variables, conditions,
loops, arrays, classes, objects, constructors, methods, access modifiers, getters/setters,
encapsulation and composition.

## B. Class Descriptions

### Student
**Fields (all `private`):** `name`, `id`, `major`, `gpa`, `credits`.

**Constructor:** `Student(String name, String id, String major)` – sets name, ID and major,
and starts with `gpa = 0.0` and `credits = 0`.

**Methods:**
- Getters and setters for all fields. Setters check the data (for example, GPA must be
  between 0.0 and 4.0, credits cannot be negative, name cannot be empty) and throw
  `IllegalArgumentException` for invalid values.
- `addCredits(int c)` – adds a positive number of credits.
- `updateGPA(double newGPA)` – sets a new GPA (with validation).
- `isHonors()` – returns `true` if GPA ≥ 3.5.
- `toString()` – returns all student information as one line of text.

### Course
**Fields (all `private`):** `courseName`, `instructor`, `students[]`.

**Composition:** a `Course` *has* an array of `Student` objects. The course is created with a
fixed size, and students are placed into seats by index.

**Methods:**
- `addStudent(Student s, int index)` – puts a student into the array. Throws an exception if
  the index is out of range, the seat is already taken, or the student is `null`.
- `courseAverageGPA()` – average GPA of all enrolled students (empty seats are skipped).
- `highestCreditStudent()` – student with the most credits.
- `toString()` – course summary with the list of all seats.

### Main
- Creates an array of 5 students, updates their GPA and credits, prints them.
- Shows error handling (invalid GPA, negative credits, wrong index, taken seat).
- Creates a `Course`, adds students, prints the course, the highest-credit student and the average GPA.
- Static methods for array processing:
  - `Student getTopStudent(Student[] arr)` – student with the highest GPA
  - `int countHonors(Student[] arr)` – number of honors students
  - `int totalCredits(Student[] arr)` – sum of all credits

## C. Instructions to Compile and Run

Requirements: JDK 17 or newer.

```bash
cd src
javac *.java
java Main
```

## D. Screenshots

**Creating and updating students:**

![Students](docs/screenshots/output1.png)

**Course and array processing:**

![Course](docs/screenshots/output2.png)

## E. Reflection

In this assignment I learned how to build a small program from several connected classes in Java.
I understood the difference between a class and an object, and how a constructor creates a new
Student with default values. I practiced using arrays of objects, loops and conditions to calculate
the average GPA, the student with the most credits, the number of honors students and the total
credits. I also learned how composition works: the Course class does not copy student data, it
simply holds an array of Student objects and works with them. Another useful topic was error
handling. By throwing exceptions for an invalid GPA, negative credits or a wrong array index,
I made the program safer and easier to debug.

The biggest challenges were not only in the code. At the beginning I had problems with Git and
GitHub: I created the repository in the wrong folder, the repository used an incompatible hash
algorithm, and the SSH connection did not work, so I switched to HTTPS and recreated the
repository. I also had to set up the JDK in IntelliJ before I could run the program. Another
detail I had to be careful with was empty seats in the Course array, which contain null, so every
loop needs a null check. Encapsulation helped me a lot: because all fields are private and can
be changed only through validated setters, a Student can never get a wrong GPA or negative credits.
Overall, OOP made the code more organized, because each class has one clear responsibility,
and it is easier to read, test and change.