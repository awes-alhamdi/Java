import java.util.ArrayList;
import java.util.Scanner;
class Matiere{
     private String nom;
    private double coefficient;

    public Matiere(String nom, double coefficient) {
        this.nom = nom;
        this.coefficient = coefficient;
    }

    public String toString() {
        return nom + " de coefficient " + coefficient;
    }
}
class Etudiant{
    private String numeroCarteEtudiant;
    private String nom;
    private String prenom;
    private ArrayList<Matiere> listeMatieres;
    public Etudiant(String numero, String nom, String prenom) {
        this.numeroCarteEtudiant = numero;
        this.nom = nom;
        this.prenom = prenom;
        this.listeMatieres = new ArrayList<>();
    }
    public Etudiant(Etudiant e) {
        this.numeroCarteEtudiant = e.numeroCarteEtudiant;
        this.nom = e.nom;
        this.prenom = e.prenom;
        this.listeMatieres = new ArrayList<>(e.listeMatieres);
    }
    public void ajouterMatiere(Matiere m) {
        listeMatieres.add(m);
    }
    public void afficherDetails() {
        System.out.println("Etudiant : " + nom + " " + prenom);
        System.out.println("Les matières que l'étudiant suit : ");
        for (Matiere m : listeMatieres) {
            System.out.println(m.toString());
        }
    }
}
public class GestionEtudiants {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        ArrayList<Etudiant> liste = new ArrayList<>(); 
        System.out.print("Combien d'étudiants voulez-vous ajouter ? ");
        int n = sc.nextInt();
        sc.nextLine();
         for (int i = 0; i < n; i++) {
            System.out.println("Saisissez les détails de l'étudiant " + (i + 1) + " :");

            System.out.print("numeroCarteEtudiant : ");
            String num = sc.nextLine();

            System.out.print("Nom : ");
            String nom = sc.nextLine();

            System.out.print("Prénom : ");
            String prenom = sc.nextLine();
             Etudiant e = new Etudiant(num, nom, prenom);

            System.out.print("Combien de matières pour cet étudiant ? ");
            int nbMat = sc.nextInt();
            sc.nextLine();
            for (int j = 0; j < nbMat; j++) {
                System.out.println("Saisissez les détails du matière " + (j + 1) + " :");

                System.out.print("nom : ");
                String nomMat = sc.nextLine();

                System.out.print("Coefficient : ");
                double coef = sc.nextDouble();
                sc.nextLine();

                Matiere m = new Matiere(nomMat, coef);
                e.ajouterMatiere(m);
            }
              liste.add(e);
        }
         System.out.println("\nListe des étudiants et leurs matières : ");
        for (Etudiant et : liste) {
            et.afficherDetails();
            System.out.println();
        }

        sc.close();

    }    
}
