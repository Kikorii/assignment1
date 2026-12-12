public class Student {

    private String name;
    private String id;
    private String major;
    private double gpa;
    private int credits;

    public static final double HONORS_GPA = 3.5;
    public static final double MAX_GPA = 4.0;

    public Student(String name, String id, String major) {
        setName(name);
        setId(id);
        setMajor(major);
        this.gpa = 0.0;
        this.credits = 0;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public String getMajor() {
        return major;
    }

    public double getGpa() {
        return gpa;
    }

    public int getCredits() {
        return credits;
    }


    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name.trim();
    }

    public void setId(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("ID cannot be empty.");
        }
        this.id = id.trim();
    }

    public void setMajor(String major) {
        if (major == null || major.trim().isEmpty()) {
            throw new IllegalArgumentException("Major cannot be empty.");
        }
        this.major = major.trim();
    }

    public void setGpa(double gpa) {
        if (gpa < 0.0 || gpa > MAX_GPA) {
            throw new IllegalArgumentException("GPA must be between 0.0 and " + MAX_GPA + ".");
        }
        this.gpa = gpa;
    }

    public void setCredits(int credits) {
        if (credits < 0) {
            throw new IllegalArgumentException("Credits cannot be negative.");
        }
        this.credits = credits;
    }


    public void addCredits(int c) {
        if (c <= 0) {
            throw new IllegalArgumentException("Added credits must be positive.");
        }
        this.credits += c;
    }

    public void updateGPA(double newGPA) {
        setGpa(newGPA);
    }

    public boolean isHonors() {
        return gpa >= HONORS_GPA;
    }

    @Override
    public String toString() {
        return String.format("Student{name='%s', id='%s', major='%s', gpa=%.2f, credits=%d, honors=%s}",
                name, id, major, gpa, credits, isHonors() ? "yes" : "no");
    }
}
