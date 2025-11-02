// PolymorphismDemo.java
class Parent { void show(){ System.out.println("Parent show"); } }
class Child extends Parent { void show(){ System.out.println("Child show"); } void callSuper(){ super.show(); } }
public class PolymorphismDemo {
    public static void main(String[] args) {
        Parent p = new Child(); p.show(); // Child show
        Child c = new Child(); c.callSuper();
    }
}
