// ControlFlowExamples.java
public class ControlFlowExamples {
    public static void main(String[] args) {
        int num = 7; // sample value
        if (num % 2 == 0) System.out.println(num + " is Even");
        else System.out.println(num + " is Odd");

        int n = 10;
        System.out.print("Fibonacci first 10: ");
        int a = 0, b = 1;
        for (int k = 0; k < n; k++) {
            System.out.print(a + " ");
            int t = a + b; a = b; b = t;
        }
        System.out.println();
    }
}
