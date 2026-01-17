import java.util.Scanner;
public class ex2 {
public static void main(String[] args) {
     Scanner scanner = new Scanner(System.in);
        System.out.print("Entrez une chaîne de caractères : ");
        String chaine = scanner.nextLine();
        int compteur = 0;
        for (char c : chaine.toCharArray()) {
            compteur++;
        }
        System.out.println("Le nombre total de caractères est : " + compteur);
        scanner.close();
}    
}
