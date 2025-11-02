// MethodsExample.java
class Utils {
    static int max(int a,int b,int c){ return Math.max(a, Math.max(b,c)); }
    static double max(double a,double b){ return Math.max(a,b); }
}
public class MethodsExample {
    public static void main(String[] args) {
        System.out.println("Max of 3 ints: " + Utils.max(5,9,3));
        System.out.println("Max of 2 doubles: " + Utils.max(4.5, 3.2));
    }
}
