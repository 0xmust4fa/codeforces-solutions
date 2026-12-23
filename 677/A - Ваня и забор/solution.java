import java.util.Scanner;
 
public class Vanya_and_Fence {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int a = input.nextInt();
        int[] height = new int[n];
        int count = 0;
 
        for (int i = 0; i < n; i++) height[i] = input.nextInt();
 
        for (int j = 0; j < n; j++){
            if (height[j] > a) count += 2; else count++;
        }
        System.out.println(count);
        input.close();
    }
}