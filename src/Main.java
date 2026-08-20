public class Main {

    public static void main(String[] args) {

        Student s1 = new Student();

        Student s2 = new Student("Akilan", 20, "AI and Data Science");

        Student s3 = new Student(s2);

        System.out.println("Student 1 details:");
        s1.showDetails();

        System.out.println("Student 2 details:");
        s2.showDetails();

        System.out.println("Student 3 details (copied from Student 2):");
        s3.showDetails();
    }
}

class Student {

    String name;
    int age;
    String course;

    Student() {
        name = "Not given";
        age = 0;
        course = "Not assigned";
    }

    Student(String n, int a, String c) {
        name = n;
        age = a;
        course = c;
    }

    Student(Student s) {
        name = s.name;
        age = s.age;
        course = s.course;
    }

    void showDetails() {
        System.out.println("Name   : " + name);
        System.out.println("Age    : " + age);
        System.out.println("Course : " + course);
        System.out.println();
    }
}