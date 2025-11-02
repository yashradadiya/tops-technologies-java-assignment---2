// StudentClassDemo.java
class Student {
    String name; int age;
    Student() { this.name = "Default"; this.age = 18; }
    Student(String n, int a) { this.name = n; this.age = a; }
    void display() { System.out.println("Name: " + name + ", Age: " + age); }
}
public class StudentClassDemo {
    public static void main(String[] args) {
        Student s1 = new Student("Alice", 20);
        Student s2 = new Student();
        s1.display(); s2.display();
    }
}
