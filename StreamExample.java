import java.util.*;

public class StreamExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your full name:");
        String name = sc.nextLine();  // Reads whole line

        System.out.println("You entered: " + name);
     sc.close();
    }
}
