import java.util.ArrayList;
import java.util.Scanner;

class Habitation {
    protected String proprietaire;
    protected String adresse;
    protected double surface;

    public Habitation(String p, String a, double s) {
        this.proprietaire = p;
        this.adresse = a;
        this.surface = s;
    }

    public double Calculimpot() {
        return surface * 4;
    }

    public void Affiche() {
        System.out.println("Propriétaire : " + proprietaire);
        System.out.println("Adresse : " + adresse);
        System.out.println("Surface : " + surface + " m2");
        System.out.println("Impôt : " + Calculimpot());
    }
}

class HabitationIndividuelle extends Habitation {
    private int nbPieces;
    private boolean piscine;

    public HabitationIndividuelle(String p, String a, double s, int nbPieces, boolean piscine) {
        super(p, a, s);
        this.nbPieces = nbPieces;
        this.piscine = piscine;
    }

    @Override
    public double Calculimpot() {
        double imp = super.Calculimpot() + (200 * nbPieces);
        if (piscine)
            imp += 1000;
        return imp;
    }

    @Override
    public void Affiche() {
        super.Affiche();
        System.out.println("Nombre de pièces : " + nbPieces);
        System.out.println("Piscine : " + (piscine ? "Oui" : "Non"));
    }
}

class HabitationProfessionnelle extends Habitation {
    private int nbEmployes;

    public HabitationProfessionnelle(String p, String a, double s, int nbEmployes) {
        super(p, a, s);
        this.nbEmployes = nbEmployes;
    }

    @Override
    public double Calculimpot() {
        return super.Calculimpot() + (2000 * (nbEmployes / 10));
    }

    @Override
    public void Affiche() {
        super.Affiche();
        System.out.println("Nombre d'employés : " + nbEmployes);
    }
}

class Employe {
    protected String Nom;
    protected String Matricule;
    protected double SalaireBase;

    public Employe(String n, String m, double s) {
        Nom = n;
        Matricule = m;
        SalaireBase = s;
    }

    public double CalculSalaire() {
        return SalaireBase;
    }

    public void Affiche() {
        System.out.println("Nom : " + Nom);
        System.out.println("Matricule : " + Matricule);
        System.out.println("Salaire total : " + CalculSalaire());
    }
}

class Ouvrier extends Employe {
    private int HeuresSupp;

    public Ouvrier(String n, String m, double s, int h) {
        super(n, m, s);
        HeuresSupp = h;
    }

    @Override
    public double CalculSalaire() {
        return SalaireBase + HeuresSupp * 10;
    }

    @Override
    public void Affiche() {
        super.Affiche();
        System.out.println("Heures supplémentaires : " + HeuresSupp);
    }
}

class Cadre extends Employe {
    private int Grade;

    public Cadre(String n, String m, double s, int g) {
        super(n, m, s);
        Grade = g;
    }

    @Override
    public double CalculSalaire() {
        switch (Grade) {
            case 1: return SalaireBase + 500;
            case 2: return SalaireBase + 1000;
            case 3: return SalaireBase + 1500;
            case 4: return SalaireBase + 2000;
            default: return SalaireBase;
        }
    }

    @Override
    public void Affiche() {
        super.Affiche();
        System.out.println("Grade : " + Grade);
    }
}

class Contractuel extends Employe {
    private int DureeContrat;

    public Contractuel(String n, String m, double s, int d) {
        super(n, m, s);
        DureeContrat = d;
    }

    @Override
    public double CalculSalaire() {
        return (DureeContrat >= 12) ? SalaireBase + 100 : SalaireBase;
    }

    @Override
    public void Affiche() {
        super.Affiche();
        System.out.println("Durée du contrat : " + DureeContrat + " mois");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Habitation> habitations = new ArrayList<>();
        ArrayList<Employe> employes = new ArrayList<>();

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Ajouter une habitation");
            System.out.println("2 - Ajouter un employé");
            System.out.println("3 - Afficher habitations");
            System.out.println("4 - Afficher employés");
            System.out.println("0 - Quitter");
            int choix = sc.nextInt();
            sc.nextLine();

            if (choix == 0) break;

            switch (choix) {
                case 1:
                    System.out.println("Type habitation (1-simple, 2-individuelle, 3-professionnelle):");
                    int t = sc.nextInt(); sc.nextLine();

                    System.out.print("Propriétaire : ");
                    String p = sc.nextLine();
                    System.out.print("Adresse : ");
                    String a = sc.nextLine();
                    System.out.print("Surface : ");
                    double s = sc.nextDouble(); sc.nextLine();

                    if (t == 1) {
                        habitations.add(new Habitation(p, a, s));
                    } else if (t == 2) {
                        System.out.print("Nombre de pièces : ");
                        int nb = sc.nextInt();
                        System.out.print("Piscine true/false : ");
                        boolean pis = sc.nextBoolean();
                        sc.nextLine();
                        habitations.add(new HabitationIndividuelle(p, a, s, nb, pis));
                    } else {
                        System.out.print("Nombre d'employés : ");
                        int ne = sc.nextInt();
                        sc.nextLine();
                        habitations.add(new HabitationProfessionnelle(p, a, s, ne));
                    }
                    break;

                case 2:
                    System.out.println("Type employé (1-ouvrier, 2-cadre, 3-contractuel):");
                    int te = sc.nextInt(); sc.nextLine();
                    System.out.print("Nom : ");
                    String nom = sc.nextLine();
                    System.out.print("Matricule : ");
                    String mat = sc.nextLine();
                    System.out.print("Salaire de base : ");
                    double sb = sc.nextDouble(); sc.nextLine();

                    if (te == 1) {
                        System.out.print("Heures supp : ");
                        int h = sc.nextInt(); sc.nextLine();
                        employes.add(new Ouvrier(nom, mat, sb, h));
                    } else if (te == 2) {
                        System.out.print("Grade (1-4) : ");
                        int g = sc.nextInt(); sc.nextLine();
                        employes.add(new Cadre(nom, mat, sb, g));
                    } else {
                        System.out.print("Durée contrat (mois) : ");
                        int d = sc.nextInt(); sc.nextLine();
                        employes.add(new Contractuel(nom, mat, sb, d));
                    }
                    break;

                case 3:
                    for (Habitation h : habitations) {
                        h.Affiche();
                        System.out.println();
                    }
                    break;

                case 4:
                    for (Employe e : employes) {
                        e.Affiche();
                        System.out.println();
                    }
                    break;
            }
        }
        sc.close();
    }
}
