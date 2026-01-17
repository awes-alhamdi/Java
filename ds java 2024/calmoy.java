import java.util.ArrayList;
import java.util.Scanner;
public class calmoy{
     public static double calculerDureeMoyenne(ArrayList<Integer> durees) {
        if (durees.isEmpty()) return 0;

        int somme = 0;
        for (int d : durees) {
            somme += d;
        }
        return (double) somme / durees.size();
    }
public static void main(String[]args){
Scanner sc = new Scanner(System.in);
        ArrayList<Integer> durees = new ArrayList<>();
        System.out.print("Entrez le nombre d'appels enregistrés : ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            int duree;
            do {
                System.out.print("Entrez la durée de l'appel (" + i + ") en minutes : ");
                duree = sc.nextInt();
                if (duree <= 0) {
                    System.out.println("Veuillez entrer des durées positives uniquement !");
                }
            } while (duree <= 0);
            durees.add(duree);
        }
        double moyenne = calculerDureeMoyenne(durees);
        System.out.println("La durée moyenne des appels est de : " + moyenne + " minutes.");
}
}
