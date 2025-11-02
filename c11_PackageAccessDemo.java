// PackageAccessDemo.java
public class PackageAccessDemo {
    private int secret = 42;
    int defVal = 10; // default
    protected int prot = 20;
    public int pub = 30;
    public static void main(String[] args) {
        PackageAccessDemo p = new PackageAccessDemo();
        System.out.println("private (same class): " + p.secret);
        System.out.println("default: " + p.defVal);
        System.out.println("protected: " + p.prot);
        System.out.println("public: " + p.pub);
    }
}
