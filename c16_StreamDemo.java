// StreamDemo.java
import java.io.*;
public class StreamDemo {
    public static void main(String[] args) {
        String src = "sample.txt", dst = "copy_sample.txt";
        try (FileInputStream fis = new FileInputStream(src); FileOutputStream fos = new FileOutputStream(dst)) {
            byte[] buf = new byte[1024]; int r;
            while ((r = fis.read(buf)) != -1) fos.write(buf,0,r);
            System.out.println("File copied to " + dst);
        } catch (Exception e) { e.printStackTrace(); }
    }
}
