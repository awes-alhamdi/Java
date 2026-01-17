import java.util.Scanner;

interface Rechargeable {
    void recharger(int minutes);
}
abstract class Vehicule {
    protected double vitesse;

    public Vehicule(double vitesse) {
        this.vitesse = vitesse;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Vehicule)) return false;
        Vehicule v = (Vehicule) o;
        return this.vitesse == v.vitesse;
    }

    public abstract void deplacer(int distance);
}

class VoitureElectrique extends Vehicule implements Rechargeable {

    private double batterie;

    public VoitureElectrique() {
        super(120);
        batterie = 100;
    }

    @Override
    public void deplacer(int distance) {
        try {
            double temps = (double) distance / vitesse;
            System.out.println("[Voiture] temps = " + temps + " h");
            batterie -= 20;
            if (batterie < 0) batterie = 0;
        } catch (Exception e) {
            System.out.println("Erreur déplacement voiture");
        }
    }

    @Override
    public void recharger(int minutes) {
        batterie += minutes * 2;
        if (batterie > 100) batterie = 100;
    }

    public double getBatterie() {
        return batterie;
    }
}

class Velo extends Vehicule {

    public Velo() {
        super(25);
    }

    @Override
    public void deplacer(int distance) {
        try {
            double temps = (double) distance / vitesse;
            System.out.println("[Vélo] temps = " + temps + " h");
        } catch (Exception e) {
            System.out.println("Erreur déplacement vélo");
        }
    }
}

class Drone extends Vehicule implements Rechargeable {

    private double batterie;

    public Drone() {
        super(60);
        batterie = 100;
    }

    @Override
    public void deplacer(int distance) {
        try {
            double temps = (double) distance / vitesse;
            System.out.println("[Drone] temps = " + temps + " h");
            batterie -= 10;
            if (batterie < 0) batterie = 0;
        } catch (Exception e) {
            System.out.println("Erreur déplacement drone");
        }
    }

    @Override
    public void recharger(int minutes) {
        batterie += minutes * 5;
        if (batterie > 100) batterie = 100;
    }

    public double getBatterie() {
        return batterie;
    }
}

class TrottinetteElectrique extends Vehicule implements Rechargeable {

    private double batterie;

    public TrottinetteElectrique() {
        super(35);
        batterie = 100;
    }

    @Override
    public void deplacer(int distance) {
        try {
            double temps = (double) distance / vitesse;
            System.out.println("[Trottinette] temps = " + temps + " h");
            batterie -= 15;
            if (batterie < 0) batterie = 0;
        } catch (Exception e) {
            System.out.println("Erreur déplacement trottinette");
        }
    }

    @Override
    public void recharger(int minutes) {
        batterie += minutes * 3;
        if (batterie > 100) batterie = 100;
    }

    public double getBatterie() {
        return batterie;
    }
}

public class tra {

    public static void removeAt(Vehicule[] tab, int id, int size) {
        for (int i = id; i < size - 1; i++) {
            tab[i] = tab[i + 1];
        }
        tab[size - 1] = null;
    }

    public static void main(String[] args) {

        Vehicule[] tab = new Vehicule[10];
        int index = 0;
        Scanner sc = new Scanner(System.in);

        int choix;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1- Ajouter voiture électrique");
            System.out.println("2- Ajouter vélo");
            System.out.println("3- Ajouter drone");
            System.out.println("4- Ajouter trottinette");
            System.out.println("5- Parcourir tableau et déplacer(120)");
            System.out.println("6- Tester equals entre 0 et 1");
            System.out.println("7- Supprimer un véhicule");
            System.out.println("0- Quitter");
            System.out.print("Votre choix: ");
            choix = sc.nextInt();

            switch (choix) {

                case 1:
                    tab[index++] = new VoitureElectrique();
                    System.out.println("Voiture ajoutée.");
                    break;

                case 2:
                    tab[index++] = new Velo();
                    System.out.println("Vélo ajouté.");
                    break;

                case 3:
                    tab[index++] = new Drone();
                    System.out.println("Drone ajouté.");
                    break;

                case 4:
                    tab[index++] = new TrottinetteElectrique();
                    System.out.println("Trottinette ajoutée.");
                    break;

                case 5:
                    for (int i = 0; i < index; i++) {
                        Vehicule v = tab[i];
                        System.out.println("\n--- Véhicule " + i + " ---");
                        v.deplacer(120);

                        if (v instanceof Rechargeable) {
                            ((Rechargeable) v).recharger(10);

                            if (v instanceof VoitureElectrique)
                                System.out.println("Batterie voiture: " + ((VoitureElectrique) v).getBatterie());
                            else if (v instanceof Drone)
                                System.out.println("Batterie drone: " + ((Drone) v).getBatterie());
                            else if (v instanceof TrottinetteElectrique)
                                System.out.println("Batterie trottinette: " + ((TrottinetteElectrique) v).getBatterie());
                        } else {
                            System.out.println("Ce véhicule ne se recharge pas.");
                        }
                    }
                    break;

                case 6:
                    if (index >= 2)
                        System.out.println("Equals ? " + tab[0].equals(tab[1]));
                    else
                        System.out.println("Pas assez de véhicules.");
                    break;

                case 7:
                    System.out.print("Index du véhicule à supprimer: ");
                    int id = sc.nextInt();
                    if (id < 0 || id >= index) {
                        System.out.println("Index invalide.");
                    } else {
                        removeAt(tab, id, index);
                        index--;
                        System.out.println("Véhicule supprimé.");
                    }
                    break;
            }

        } while (choix != 0);

        sc.close();
    }
}
