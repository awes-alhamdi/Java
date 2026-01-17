import java.util.Scanner;
public class ex3{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int n = 0;
        System.out.print("Saisissez un entier n : ");
        n = scanner.nextInt();
         int ch;
        int comptage = 1;

        while (n> 9) {
            n /= 10;
            ch = n;
            while (ch != 0) {
                comptage++;
                ch /= 10;
            }
        }
        System.out.println(comptage);


    }
}