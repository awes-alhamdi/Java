import java.util.Scanner;
import java.util.ArrayList;
class Vehicule{
    private String maker;
    private String model;
    private int serial;
    private int poid;
    public Vehicule(String maker, String model,int serial,int poid){
    this.maker=maker;
    this.model=model;
    this.serial=serial;
    this.poid=poid;        
    }
    public String getmaker(){
        return maker;
    }
    public String getmodel(){
        return model;
    }
    public int getserial(){
        return serial;
    }
    public int getpoid(){
        return poid;
    }
    public void setmaker(String maker){
        this.maker=maker;
    }
    public void setmodel(String model){
        this.model=model;
    }
    public void setserial(int serial){
        this.serial=serial;
    }
    public void setpoid(int poid){
        this.poid=poid;
    }
    @Override
    public String toString(){
         return maker + " " + model + " (SN: " + serial + ", Poids: " + poid + ")";}
}
class drone extends Vehicule{
    private int maxspeed;
    private int maxaltitude;
    public drone(String maker,String model,int serial, int poid,int maxspeed,int maxaltitude){
        super(maker,model, serial,poid);
        this.maxaltitude=maxaltitude;
        this.maxspeed=maxspeed;
    }
    public int getmaxspeed(){
        return maxspeed;
    }
    public int getmaxalt(){
        return maxaltitude;
    }
    public void setmaxspeed(int maxspeed){
        this.maxspeed=maxspeed;
    }
    public void setmaxalt(int maxaltitude){
        this.maxaltitude=maxaltitude;
    }
    @Override
    public String toString(){
        return super.toString()+ " | Max Speed: " + maxspeed + " km/h"+ " | Max Altitude: " + maxaltitude + " m";
    }

}
class Locat {
    private int id;
    private String client;
    private drone d;
    private int days;
    public Locat(int id, String client, drone d, int days) {
        this.id = id;
        this.client = client;
        this.d = d;
        this.days = days;
    }
    public int getId() { return id; }
    public String getClient() { return client; }
    public drone getDrone() { return d; }
    public int getDays() { return days; }
    @Override
    public String toString() {
        return "Location ID: " + id +
               " | Client: " + client +
               " | Durée: " + days + " jours" +
               " | Drone: " + d;
    }
}
public class DInterface {
    public static int readIntSafe(Scanner sc, String msg) {
        while (true) {
            System.out.print(msg);

            if (sc.hasNextInt()) {
                return sc.nextInt();
            } else {
                System.out.println("⚠️ Entrée invalide — veuillez entrer un nombre.");
                sc.next();
            }
        }
    }    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<drone> drones = new ArrayList<>();
        ArrayList<Locat> locations = new ArrayList<>();
        int x;
        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1- Ajouter drone");
            System.out.println("2- Lister drones");
            System.out.println("3- Créer une location");
            System.out.println("4- Lister locations");
            System.out.println("0- Quitter");
            x = readIntSafe(sc, "Votre choix: ");
            switch (x) {
                case 1:
                    System.out.println("\n→ Création d'un drone");
                    System.out.print("Maker: ");
                    String maker = sc.next();
                    System.out.print("Model: ");
                    String model = sc.next();
                    int serial = readIntSafe(sc, "Serial: ");
                    int poid = readIntSafe(sc, "Poids: ");
                    int maxspeed = readIntSafe(sc, "Max Speed: ");
                    int maxalt = readIntSafe(sc, "Max Altitude: ");
                    drone d = new drone(maker, model, serial, poid, maxspeed, maxalt);
                    drones.add(d);
                    System.out.println("✔ Drone ajouté : " + d);
                    break;
                case 2:
                    System.out.println("\n===== Liste des drones =====");
                    if (drones.isEmpty())
                        System.out.println("Aucun drone enregistré.");
                    else
                        for (int i = 0; i < drones.size(); i++)
                            System.out.println((i+1) + ") " + drones.get(i));
                    break;
                case 3:
                    if (drones.isEmpty()) {
                        System.out.println("Impossible — aucun drone disponible.");
                        break;
                    }
                    System.out.println("\n→ Sélectionner un drone :");
                    for (int i = 0; i < drones.size(); i++)
                        System.out.println((i+1) + ") " + drones.get(i));
                    int index;
                    do {
                        index = readIntSafe(sc, "Choisir numéro drone: ") - 1;
                    } while (index < 0 || index >= drones.size());
                    sc.nextLine();
                    System.out.print("Nom du client: ");
                    String client = sc.nextLine();
                    int days = readIntSafe(sc, "Durée (jours): ");
                    Locat loc = new Locat(locations.size()+1, client, drones.get(index), days);
                    locations.add(loc);
                    System.out.println("✔ Location créée : " + loc);
                    break;
                case 4:
                    System.out.println("\n===== Liste des locations =====");
                    if (locations.isEmpty())
                        System.out.println("Aucune location enregistrée.");
                    else
                        locations.forEach(System.out::println);
                    break;
                case 0:
                    System.out.println("Au revoir");
                    break;
                default:
                    System.out.println("Choix invalide");
            }
        } while (x != 0);

        sc.close();
    }
}
