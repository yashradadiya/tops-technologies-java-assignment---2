// InterfaceAbstractDemo.java
interface Payable { void pay(); }
abstract class Person { abstract void info(); }
class Employee extends Person implements Payable {
    void info(){ System.out.println("Employee info"); }
    public void pay(){ System.out.println("Employee paid"); }
}
public class InterfaceAbstractDemo {
    public static void main(String[] args) {
        Employee e = new Employee();
        e.info(); e.pay();
    }
}
