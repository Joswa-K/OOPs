class Student {

    String name;
    int age;
    String department;

    Student() {
        name = "Unknown";
        age = 0;
        department = "Not Assigned";
    }

    Student(String name, int age, String department) {
        this.name = name;
        this.age = age;
        this.department = department;
    }

    Student(Student s) {
        this.name = s.name;
        this.age = s.age;
        this.department = s.department;
    }

    void display() {
        System.out.println("Name       : " + name);
        System.out.println("Age        : " + age);
        System.out.println("Department : " + department);
        System.out.println();
    }
}

public class Main {
    public static void main(String[] args) {

        Student student1 = new Student();

        Student student2 = new Student("Akilan", 20, "Artificial Intelligence and Data Science");

        Student student3 = new Student(student2);

        System.out.println("Student 1:");
        student1.display();

        System.out.println("Student 2:");
        student2.display();

        System.out.println("Student 3:");
        student3.display();
    }
}