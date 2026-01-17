import java.util.Scanner;
public class ex4 {

    public static void main(String[] args) {
         Scanner scanner = new Scanner(System.in);
        System.out.print("Saisissez un nombre : ");
        int num = scanner.nextInt();
        String strNum = Integer.toString(num);
        if (strNum.equals(new StringBuilder(strNum).reverse().toString())) {
            System.out.println(num + " est un palindrome.");
        } else {
            System.out.println(num + " n'est pas un palindrome.");
    }
}}