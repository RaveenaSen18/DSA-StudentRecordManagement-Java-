import java.io.Serializable;

public class Student implements Serializable {
    public int roll;
    public String name;
    public String dept;
    public double marks;

    public Student(int roll, String name, String dept, double marks) {
        this.roll = roll;
        this.name = name;
        this.dept = dept;
        this.marks = marks;
    }

    public void display() {
        System.out.println("Roll: " + roll + ", Name: " + name + ", Dept: " + dept + ", Marks: " + marks);
    }
}