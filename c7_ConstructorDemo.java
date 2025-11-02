// ConstructorDemo.java
class Demo {
    Demo(){ System.out.println("Default constructor"); }
    Demo(String msg){ System.out.println("Param constructor: " + msg); }
}
public class ConstructorDemo {
    public static void main(String[] args) {
        new Demo();
        new Demo("Hello");
    }
}
