// FileIODemo.java
import java.io.*;
public class FileIODemo {
    public static void main(String[] args) {
        String fname = "sample.txt";
        try (FileWriter fw = new FileWriter(fname)) {
            fw.write("Hello\nFile I/O Demo");
        } catch (Exception e) { e.printStackTrace(); }
        try (BufferedReader br = new BufferedReader(new FileReader(fname))) {
            String line; System.out.println("File content:");
            while ((line = br.readLine()) != null) System.out.println(line);
        } catch (Exception e) { e.printStackTrace(); }
    }
}
