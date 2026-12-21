import java.util.Scanner;
 
public class Translation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String t = input.next();
        String a = input.next();
 
        String reversed = new StringBuilder(t).reverse().toString();
        System.out.println(a.equals(reversed) ? "YES" : "NO");
 
        input.close();
    }
}