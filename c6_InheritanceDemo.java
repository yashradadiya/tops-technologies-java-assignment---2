// InheritanceDemo.java
class Animal { void sound(){ System.out.println("Animal sound"); } }
class Dog extends Animal { void sound(){ System.out.println("Dog barks"); } }
public class InheritanceDemo {
    public static void main(String[] args) {
        Animal a = new Animal(); a.sound();
        Animal d = new Dog(); d.sound(); // runtime polymorphism
    }
}
