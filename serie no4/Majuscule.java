import java.util.Scanner;

public class Majuscule {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Entrez une chaîne de caractères : ");
        String chaine = scanner.nextLine();
        char premiereLettre = Character.toUpperCase(chaine.charAt(0));
        String reste = "";
        if (chaine.length() > 1) {
            reste = chaine.substring(1);}
        String resultat = premiereLettre + reste;
        System.out.println("Résultat : " + resultat);
        scanner.close();
    }
}
