import java.util.*;

// ---------- ABSTRACT CLASS ----------
abstract class Person {
    protected int id;
    protected String name;
    protected String department;

    public Person(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    abstract void showDetails();
}

// ---------- STUDENT CLASS ----------
class Student extends Person {
    private double marks;
    private int attendance;

    public Student(int id, String name, String department, double marks, int attendance) {
        super(id, name, department);
        this.marks = marks;
        this.attendance = attendance;
    }

    public int getId() {
        return id;
    }

    public void updateMarks(double marks) {
        this.marks = marks;
    }

    @Override
    void showDetails() {
        System.out.println("\nStudent ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Marks: " + marks);
        System.out.println("Attendance: " + attendance + "%");
    }
}

// ---------- FACULTY CLASS ----------
class Faculty extends Person {
    private String subject;

    public Faculty(int id, String name, String department, String subject) {
        super(id, name, department);
        this.subject = subject;
    }

    public int getId() {
        return id;
    }

    @Override
    void showDetails() {
        System.out.println("\nFaculty ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Subject: " + subject);
    }
}

// ---------- COURSE CLASS ----------
class Course {
    private int courseId;
    private String courseName;
    private int duration;

    public Course(int courseId, String courseName, int duration) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.duration = duration;
    }

    public void showCourse() {
        System.out.println("\nCourse ID: " + courseId);
        System.out.println("Course Name: " + courseName);
        System.out.println("Duration: " + duration + " months");
    }
}

// ---------- MAIN SYSTEM ----------
public class CampusManagementSystem {

    static ArrayList<Student> students = new ArrayList<>();
    static ArrayList<Faculty> faculties = new ArrayList<>();
    static ArrayList<Course> courses = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== CAMPUS MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Add Faculty");
            System.out.println("4. View Faculty");
            System.out.println("5. Add Course");
            System.out.println("6. View Courses");
            System.out.println("7. Update Student Marks");
            System.out.println("8. Delete Student");
            System.out.println("9. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1: addStudent(); break;
                case 2: viewStudents(); break;
                case 3: addFaculty(); break;
                case 4: viewFaculty(); break;
                case 5: addCourse(); break;
                case 6: viewCourses(); break;
                case 7: updateMarks(); break;
                case 8: deleteStudent(); break;
                case 9:
                    System.out.println("Exiting system...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // ---------- STUDENT METHODS ----------
    static void addStudent() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();

        System.out.print("Enter Attendance (%): ");
        int attendance = sc.nextInt();

        students.add(new Student(id, name, dept, marks, attendance));
        System.out.println("Student added successfully!");
    }

    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        for (Student s : students) {
            s.showDetails();
        }
    }

    static Student findStudent(int id) {
        for (Student s : students) {
            if (s.getId() == id)
                return s;
        }
        return null;
    }

    static void updateMarks() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        Student s = findStudent(id);
        if (s != null) {
            System.out.print("Enter new marks: ");
            double marks = sc.nextDouble();
            s.updateMarks(marks);
            System.out.println("Marks updated!");
        } else {
            System.out.println("Student not found.");
        }
    }

    static void deleteStudent() {
        System.out.print("Enter Student ID to delete: ");
        int id = sc.nextInt();

        Student s = findStudent(id);
        if (s != null) {
            students.remove(s);
            System.out.println("Student deleted.");
        } else {
            System.out.println("Student not found.");
        }
    }

    // ---------- FACULTY METHODS ----------
    static void addFaculty() {
        System.out.print("Enter Faculty ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        System.out.print("Enter Subject: ");
        String subject = sc.nextLine();

        faculties.add(new Faculty(id, name, dept, subject));
        System.out.println("Faculty added successfully!");
    }

    static void viewFaculty() {
        if (faculties.isEmpty()) {
            System.out.println("No faculty found.");
            return;
        }
        for (Faculty f : faculties) {
            f.showDetails();
        }
    }

    // ---------- COURSE METHODS ----------
    static void addCourse() {
        System.out.print("Enter Course ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Course Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Duration (months): ");
        int duration = sc.nextInt();

        courses.add(new Course(id, name, duration));
        System.out.println("Course added successfully!");
    }

    static void viewCourses() {
        if (courses.isEmpty()) {
            System.out.println("No courses available.");
            return;
        }
        for (Course c : courses) {
            c.showCourse();
        }
    }
}