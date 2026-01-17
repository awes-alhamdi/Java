class Rectangle {
    float largeur;
    float longueur;
    public Rectangle(float largeur, float longueur) {
        this.largeur = largeur;
        this.longueur = longueur;
    }
    public float perimetre() {
        return 2 * (largeur + longueur);
    }
    public float surface() {
        return largeur * longueur;
    }
    public void afficher() {
        System.out.println("Largeur : " + largeur);
        System.out.println("Longueur : " + longueur);
        System.out.println("Périmètre : " + perimetre());
        System.out.println("Surface : " + surface());
    }
}
public class TestRectangle {
    public static void main(String[] args) {
        Rectangle rect = new Rectangle(5.0f, 10.0f);
        rect.afficher();
    }
}
