import java.time.LocalDate;

class Student {
    private long id;        // number(10)
    private String name;    // varchar2(255)
    private String program; // varchar2(255)

    public Student(long id, String name, String program) {
        this.id = id;
        this.name = name;
        this.program = program;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getProgram() {
        return program;
    }

    public void setProgram(String program) {
        this.program = program;
    }

    public void displayInfo() {
        System.out.println("Student -> ID: " + id + ", Name: " + name + ", Program: " + program);
    }
}

class Instructor {
    private long id;           // number(10)
    private String name;       // varchar2(255)
    private String department; // varchar2(255)
    private String title;      // varchar2(255)

    public Instructor(long id, String name, String department, String title) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.title = title;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void displayInfo() {
        System.out.println("Instructor -> ID: " + id + ", Name: " + name
                + ", Department: " + department + ", Title: " + title);
    }
}

class Course {
    private long id;           // number(10)
    private String syllabus;   // varchar2(255)
    private String title;      // varchar2(255)
    private String credits;    // varchar2(255)
    private String prerequisite; // varchar2(255)

    public Course(long id, String syllabus, String title, String credits, String prerequisite) {
        this.id = id;
        this.syllabus = syllabus;
        this.title = title;
        this.credits = credits;
        this.prerequisite = prerequisite;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getSyllabus() {
        return syllabus;
    }

    public void setSyllabus(String syllabus) {
        this.syllabus = syllabus;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCredits() {
        return credits;
    }

    public void setCredits(String credits) {
        this.credits = credits;
    }

    public String getPrerequisite() {
        return prerequisite;
    }

    public void setPrerequisite(String prerequisite) {
        this.prerequisite = prerequisite;
    }

    public void displayInfo() {
        System.out.println("Course -> ID: " + id + ", Title: " + title
                + ", Credits: " + credits + ", Prerequisite: " + prerequisite
                + ", Syllabus: " + syllabus);
    }
}

class CourseOffering {
    private long studentId;   // StudentID : number(10)
    private long instructorId; // InstructorID : number(10)
    private long courseId;     // CourseID : number(10)
    private LocalDate time;    // Time : date
    private long sectionNo;    // SectionNo : number(10)
    private long roomId;       // RoomId : number(10)
    private long year;         // Year : number(10)
    private String semester;   // Semester : char(2)

    public CourseOffering(long studentId, long instructorId, long courseId,
                          LocalDate time, long sectionNo, long roomId,
                          long year, String semester) {
        this.studentId = studentId;
        this.instructorId = instructorId;
        this.courseId = courseId;
        this.time = time;
        this.sectionNo = sectionNo;
        this.roomId = roomId;
        this.year = year;
        this.semester = semester;
    }

    public long getStudentId() {
        return studentId;
    }

    public void setStudentId(long studentId) {
        this.studentId = studentId;
    }

    public long getInstructorId() {
        return instructorId;
    }

    public void setInstructorId(long instructorId) {
        this.instructorId = instructorId;
    }

    public long getCourseId() {
        return courseId;
    }

    public void setCourseId(long courseId) {
        this.courseId = courseId;
    }

    public LocalDate getTime() {
        return time;
    }

    public void setTime(LocalDate time) {
        this.time = time;
    }

    public long getSectionNo() {
        return sectionNo;
    }

    public void setSectionNo(long sectionNo) {
        this.sectionNo = sectionNo;
    }

    public long getRoomId() {
        return roomId;
    }

    public void setRoomId(long roomId) {
        this.roomId = roomId;
    }

    public long getYear() {
        return year;
    }

    public void setYear(long year) {
        this.year = year;
    }

    public String getSemester() {
        return semester;
    }

    public void setSemester(String semester) {
        this.semester = semester;
    }

    public void displayOffering() {
        System.out.println("CourseOffering -> StudentID: " + studentId
                + ", InstructorID: " + instructorId
                + ", CourseID: " + courseId
                + ", Time: " + time
                + ", SectionNo: " + sectionNo
                + ", RoomId: " + roomId
                + ", Year: " + year
                + ", Semester: " + semester);
    }
}

public class CourseRegistrationApp {

    public static void main(String[] args) {
        Student student = new Student(1001L, "Hasnat", "B.Sc. in CSE");
        Instructor instructor = new Instructor(201L, "Dr. Rahman", "CSE", "Professor");
        Course course = new Course(305L, "OOP, Collections, Streams", "Object-Oriented Programming", "3.0", "None");
        CourseOffering offering = new CourseOffering(
                student.getId(),
                instructor.getId(),
                course.getId(),
                LocalDate.of(2026, 12, 9),
                1L,
                402L,
                2026L,
                "F2"
        );

        student.displayInfo();
        instructor.displayInfo();
        course.displayInfo();
        offering.displayOffering();
    }
}