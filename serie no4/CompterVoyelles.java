import java.util.Scanner;

public class CompterVoyelles {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Entrez une chaîne de caractères : ");
        String chaine = scanner.nextLine();
        int compteurVoyelles = 0;
        String voyelles = "aeiouyAEIOUY";
        for (char c : chaine.toCharArray()) {
            if (voyelles.indexOf(c) != -1) {
                compteurVoyelles++;
            }
        }
        System.out.println("Le nombre de voyelles est : " + compteurVoyelles);
        scanner.close();
    }
}
