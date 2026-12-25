import java.util.Scanner;
 
public class In_Search_of_an_Easy_Problem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int hard = 0;
 
        while (n-- > 0){
            int a = input.nextInt();
            if (a == 1) hard++;
        }
        System.out.println(hard>0?"HARD":"EASY");
        input.close();
    }
}