import java.util.Scanner;
public class ex1pt2{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = 0;
        int somme=0;
        System.out.print("Saisissez un entier n : ");
        n = scanner.nextInt();
        for (int i = 1; i <= n; i++) {
            somme += i;
        }
        System.out.println("La somme des " + n + " premiers entiers est : " + somme);
    }
        
    }

