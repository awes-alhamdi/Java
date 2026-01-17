import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class Tableau {
    private static List<Integer> table = new ArrayList<>();
    public static void main(String[] args) {
        int s=0;
         Scanner scanner = new Scanner(System.in);
         System.out.print("Entrez nb case : ");
            int n = scanner.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.print("Entrez une valeur à ajouter au tableau : ");
            int valeur = scanner.nextInt();
            table.add(valeur);
        }
        System.out.println("Tableau mis à jour : " + table);
        List<Integer> negatif = new ArrayList<>();
        for (Integer element : table) {
            if (element < 0) {
                negatif.add(element);
                s+=element;
            }
        }
        System.out.println("Tableau avec les éléments négatifs : " + negatif);
        System.out.println("Nombre d'éléments négatifs : " + negatif.size());
        System.out.println("somme d'éléments négatifs : " + s);
    }
}