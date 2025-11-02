// ExceptionDemo.java
class MyException extends Exception { MyException(String m){ super(m); } }
public class ExceptionDemo {
    public static void main(String[] args) {
        try {
            int x = 5/0; // triggers ArithmeticException
        } catch (ArithmeticException e) {
            System.out.println("Caught: " + e);
        } finally {
            System.out.println("Finally block executed.");
        }
        try { throw new MyException("Custom error"); } catch (MyException me) { System.out.println("Custom: " + me.getMessage()); }
    }
}
