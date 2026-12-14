class Student {
    String name;
    int age;
    String department;

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Department: " + department);
    }
}

public class StudentDetails {
    public static void main(String[] args) {
        Student student = new Student();

        student.name = "Balaji";
        student.age = 21;
        student.department = "ECE";

        student.displayDetails();
    }
}
