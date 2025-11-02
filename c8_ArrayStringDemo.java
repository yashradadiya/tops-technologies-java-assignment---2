// ArrayStringDemo.java
public class ArrayStringDemo {
    public static void main(String[] args) {
        int[][] A = {{1,2},{3,4}}, B = {{5,6},{7,8}};
        int[][] C = new int[2][2];
        for(int i=0;i<2;i++) for(int j=0;j<2;j++) C[i][j]=A[i][j]+B[i][j];
        System.out.println("Matrix sum:");
        for(int i=0;i<2;i++){ for(int j=0;j<2;j++) System.out.print(C[i][j] + " "); System.out.println(); }
        String s = "level"; String rev = new StringBuilder(s).reverse().toString();
        System.out.println(s + " reversed is " + rev + ". Palindrome? " + s.equals(rev));
    }
}
