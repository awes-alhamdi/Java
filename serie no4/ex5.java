import java.util.Scanner;
public class ex5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Entrez une chaîne de caractères : ");
        String chaine = scanner.nextLine();
        String resultat = chaine.replace(' ', '-');
        System.out.println("Résultat : " + resultat);
        scanner.close();
    }
}
