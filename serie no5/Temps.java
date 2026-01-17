class Temps1 {
    private int hr;
    private int min;
    private int sec;

    Temps1() { this(0,0,0); }
    Temps1(int h) { this(h,0,0); }
    Temps1(int h,int m) { this(h,m,0); }
    Temps1(int h,int m,int s) { hr=h; min=m; sec=s; }
    Temps1(Temps t) { if (t!=null) { hr=t.hr; min=t.min; sec=t.sec; } }

    int getHeures() { return hr; }
    int getMinutes() { return min; }
    int getSecondes() { return sec; }

    void afficher() { System.out.printf("%02d:%02d:%02d\n", hr, min, sec); }

    void ajouterHeures(int h) {
        hr = (hr + h) % 24;
        if (hr < 0) hr += 24;
    }

    void ajouterMinutes(int m) {
        min += m;
        while (min >= 60) { ajouterHeures(1); min -= 60; }
        while (min < 0)  { ajouterHeures(-1); min += 60; }
    }

    void ajouterSecondes(int s) {
        sec += s;
        while (sec >= 60) { ajouterMinutes(1); sec -= 60; }
        while (sec < 0)  { ajouterMinutes(-1); sec += 60; }
    }
}

public class Temps {
    public static void main(String[] args) {
        Temps t1 = new Temps1();
        Temps t2 = new Temps(10);
        Temps t3 = new Temps(5, 45);
        Temps t4 = new Temps(2, 30, 15);
        Temps t5 = new Temps(t3);

        System.out.println("== Constructeurs ==");
        t1.afficher();
        t2.afficher();
        t3.afficher();
        t4.afficher();
        t5.afficher();

        System.out.println("\n== Ajouts ==");
        t4.ajouterSecondes(45);
        t4.afficher();
        t4.ajouterMinutes(30);
        t4.afficher();
        t4.ajouterHeures(5);
        t4.afficher();
    }
}
