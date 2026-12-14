package model;

public class Student {
    private String rollNo, name, course, email;
    private int semester, xp;

    public Student(String rollNo, String name, String course, String email, int semester, int xp) {
        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
        this.email = email;
        this.semester = semester;
        this.xp = xp;
    }

    public String getRollNo() { return rollNo; }
    public String getName() { return name; }
    public String getCourse() { return course; }
    public String getEmail() { return email; }
    public int getSemester() { return semester; }
    public int getXp() { return xp; }

    public void display() {
        System.out.println("\n------ STUDENT PROFILE ------");
        System.out.println("Roll Number: " + rollNo + "\nName: " + name + "\nCourse: " + course +
                "\nEmail: " + email + "\nSemester: " + semester + "\nTotal XP: " + xp);
    }
}
