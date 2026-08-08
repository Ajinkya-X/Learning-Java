import java.util.ArrayList;

class Student {
    int id;
    String name;
    double marks;

    Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("--------------------");
    }
}

public class StudentMgmt {

    public static void main(String[] args) {

        ArrayList<Student> list = new ArrayList<>();

        list.add(new Student(101, "Ajinkya", 85));
        list.add(new Student(102, "Rahul", 72));
        list.add(new Student(103, "Amit", 91));
        list.add(new Student(104, "Sneha", 78));

        System.out.println("All Students:");
        System.out.println("--------------------");

        for (Student s : list) {
            s.display();
        }

        // Find student with highest marks
        Student topper = list.get(0);

        for (Student s : list) {
            if (s.marks > topper.marks) {
                topper = s;
            }
        }

        System.out.println("Topper:");
        topper.display();

        // Calculate average marks
        double total = 0;

        for (Student s : list) {
            total = total + s.marks;
        }

        double average = total / list.size();

        System.out.println("Average Marks: " + average);
    }
}