import java.util.*;
public class ascii {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    
    System.out.println("Enter the value of char");
    char ch = sc.next().charAt(0);
    int ascii = (int)ch;
    System.out.println(ascii);

    }
}
