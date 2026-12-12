public class Course {

    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int size) {
        setCourseName(courseName);
        setInstructor(instructor);
        if (size <= 0) {
            throw new IllegalArgumentException("Course size must be positive.");
        }
        this.students = new Student[size];
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        if (courseName == null || courseName.trim().isEmpty()) {
            throw new IllegalArgumentException("Course name cannot be empty.");
        }
        this.courseName = courseName.trim();
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        if (instructor == null || instructor.trim().isEmpty()) {
            throw new IllegalArgumentException("Instructor name cannot be empty.");
        }
        this.instructor = instructor.trim();
    }

    public int getCapacity() {
        return students.length;
    }

    public int getEnrolledCount() {
        int count = 0;
        for (Student s : students) {
            if (s != null) {
                count++;
            }
        }
        return count;
    }

    public void addStudent(Student s, int index) {
        if (s == null) {
            throw new IllegalArgumentException("Student cannot be null.");
        }
        if (index < 0 || index >= students.length) {
            throw new IndexOutOfBoundsException(
                    "Index " + index + " is out of range (0-" + (students.length - 1) + ").");
        }
        if (students[index] != null) {
            throw new IllegalStateException("Seat " + index + " is already taken.");
        }
        students[index] = s;
    }

    public double courseAverageGPA() {
        double sum = 0.0;
        int count = 0;
        for (Student s : students) {
            if (s != null) {
                sum += s.getGpa();
                count++;
            }
        }
        return count == 0 ? 0.0 : sum / count;
    }

    public Student highestCreditStudent() {
        Student best = null;
        for (Student s : students) {
            if (s != null && (best == null || s.getCredits() > best.getCredits())) {
                best = s;
            }
        }
        return best;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Course: ").append(courseName)
          .append(" | Instructor: ").append(instructor)
          .append(" | Enrolled: ").append(getEnrolledCount()).append("/").append(students.length)
          .append(String.format(" | Average GPA: %.2f", courseAverageGPA()));
        for (int i = 0; i < students.length; i++) {
            sb.append("\n  [").append(i).append("] ")
              .append(students[i] == null ? "(empty seat)" : students[i].toString());
        }
        return sb.toString();
    }
}