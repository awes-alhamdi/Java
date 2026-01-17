import java.util.Scanner;
public class ex2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = 0;
        System.out.print("Saisissez un entier n : ");
        n = scanner.nextInt();
        for (int i = 1; i <= n; i++) {
            if (i%2==0) {
                System.out.println(i+" est paire");
            }
        }
        
    }
}