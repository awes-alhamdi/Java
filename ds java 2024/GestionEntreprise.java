import java.util.ArrayList;
import java.util.Scanner;
class Conge {
    private String dateDebut;
    private String dateFin;
    private String motif;

    public Conge(String dateDebut, String dateFin, String motif) {
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.motif = motif;
    }

    public String toString() {
        return "Congé du " + dateDebut + " au " + dateFin + " - Motif : " + motif;
    }
}

class Employe {
    private String numeroCarteIdentite;
    private String nom;
    private String prenom;
    private String poste;
    private ArrayList<Conge> listeConges;
    public Employe(String numeroCarteIdentite, String nom, String prenom, String poste) {
        this.numeroCarteIdentite = numeroCarteIdentite;
        this.nom = nom;
        this.prenom = prenom;
        this.poste = poste;
        this.listeConges = new ArrayList<>();
    }
    public Employe(Employe e) {
        this.numeroCarteIdentite = e.numeroCarteIdentite;
        this.nom = e.nom;
        this.prenom = e.prenom;
        this.poste = e.poste;
        this.listeConges = new ArrayList<>(e.listeConges);
    }

    public void ajouterConge(Conge conge) {
        listeConges.add(conge);
    }

    public String toString() {
        return "Employé : " + nom + " " + prenom + "\n"
             + "Numéro d'identité : " + numeroCarteIdentite + "\n"
             + "Poste : " + poste;
    }

    public void afficherDetails() {
        System.out.println(this.toString());
        System.out.println("Congés pris :");
        if (listeConges.isEmpty()) {
            System.out.println("Aucun congé enregistré.");
        } else {
            for (Conge c : listeConges) {
                System.out.println(c);
            }
        }
    }
}

public class GestionEntreprise {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Employe> listeEmployes = new ArrayList<>();

        System.out.print("Combien d'employés voulez-vous ajouter ? ");
        int nbEmployes = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= nbEmployes; i++) {
            System.out.println("\nSaisissez les détails de l'employé " + i + ":");

            System.out.print("Numéro de carte d'identité : ");
            String cin = sc.nextLine();

            System.out.print("Nom : ");
            String nom = sc.nextLine();

            System.out.print("Prénom : ");
            String prenom = sc.nextLine();

            System.out.print("Poste : ");
            String poste = sc.nextLine();

            Employe e = new Employe(cin, nom, prenom, poste);

            System.out.print("Combien de congés pour cet employé ? ");
            int nbConges = sc.nextInt();
            sc.nextLine();

            for (int j = 1; j <= nbConges; j++) {
                System.out.println("\nSaisissez les détails du congé " + j + ":");
                System.out.print("Date de début (format JJ-MM-AAAA) : ");
                String debut = sc.nextLine();

                System.out.print("Date de fin (format JJ-MM-AAAA) : ");
                String fin = sc.nextLine();

                System.out.print("Motif : ");
                String motif = sc.nextLine();

                Conge conge = new Conge(debut, fin, motif);
                e.ajouterConge(conge);
            }

            listeEmployes.add(e);
        }
        System.out.println("\n===== Liste des employés et leurs congés =====");
        for (Employe e : listeEmployes) {
            e.afficherDetails();
        }

        sc.close();
    }
}
