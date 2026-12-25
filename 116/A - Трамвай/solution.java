import java.util.Scanner;
 
public class Tram {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int currentPassengers = 0;
        int maxCapacity = 0;
 
        while (n-- > 0){
            int a = input.nextInt();
            int b = input.nextInt();
            currentPassengers = currentPassengers - a + b;
            maxCapacity = Math.max(currentPassengers, maxCapacity);
        }
        System.out.println(maxCapacity);
        input.close();
    }
}