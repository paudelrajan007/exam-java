import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        InputStream is = System.in;
        OutputStream os = System.out;

        os.write("Enter a character: ".getBytes());
        int ch = is.read();

        os.write(("You entered: " + (char)ch).getBytes());
    }
}
