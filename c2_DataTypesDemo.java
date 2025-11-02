// DataTypesDemo.java
public class DataTypesDemo {
    public static void main(String[] args) {
        int a = 10, b = 3;
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b (int) = " + (a / b));
        double div = (double) a / b;
        System.out.println("a / b (double) = " + div);
        double d = 9.78; int i = (int) d;
        System.out.println("Explicit cast double->int: " + i);
    }
}
