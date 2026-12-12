public class Main {

    public static void main(String[] args) {

        printHeader("1. Creating students");
        Student[] students = {
                new Student("Aruzhan Kanat", "S001", "Big Data Analisis"),
                new Student("Daniyar Sadykov", "S002", "Software Engineering"),
                new Student("Aigerim Nurlanova", "S003", "Smart Technologies"),
                new Student("Timur Akhmetov", "S004", "IT Management"),
                new Student("Madina Seitkali", "S005", "Cybersecurity")
        };
        for (Student s : students) {
            System.out.println(s);
        }

        printHeader("2. Updating GPA and credits");
        double[] newGpas = {3.8, 3.2, 3.95, 2.7, 3.5};
        int[] newCredits = {60, 45, 72, 30, 58};
        for (int i = 0; i < students.length; i++) {
            students[i].updateGPA(newGpas[i]);
            students[i].addCredits(newCredits[i]);
            System.out.println(students[i]);
        }

        printHeader("3. Error handling demo");
        try {
            students[0].updateGPA(5.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught error: " + e.getMessage());
        }
        try {
            students[1].addCredits(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught error: " + e.getMessage());
        }

        printHeader("4. Course");
        Course course = new Course("Object-Oriented Programming", "Dr. Smith", 6);
        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
        }
        try {
            course.addStudent(students[0], 10);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Caught error: " + e.getMessage());
        }
        try {
            course.addStudent(students[1], 0);
        } catch (IllegalStateException e) {
            System.out.println("Caught error: " + e.getMessage());
        }
        System.out.println(course);
        System.out.println("Highest-credit student: " + course.highestCreditStudent());
        System.out.printf("Course average GPA: %.2f%n", course.courseAverageGPA());

        printHeader("5. Student array processing");
        System.out.println("Top student (highest GPA): " + getTopStudent(students));
        System.out.println("Number of honors students: " + countHonors(students));
        System.out.println("Total credits earned: " + totalCredits(students));
    }

    public static Student getTopStudent(Student[] arr) {
        if (arr == null || arr.length == 0) {
            return null;
        }
        Student top = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i].getGpa() > top.getGpa()) {
                top = arr[i];
            }
        }
        return top;
    }

    public static int countHonors(Student[] arr) {
        int count = 0;
        for (Student s : arr) {
            if (s.isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        int total = 0;
        for (Student s : arr) {
            total += s.getCredits();
        }
        return total;
    }

    private static void printHeader(String title) {
        System.out.println("\n===== " + title + " =====");
    }
}