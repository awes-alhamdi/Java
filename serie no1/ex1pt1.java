public class ex1pt1 {

    public static void main(String[] args) {
        int n = 100;
        long somme = 0;
        for (int i = 1; i <= n; i++) {
            somme += i;
        }
        System.out.println("La somme des " + n + " premiers entiers est : " + somme);
    }
}