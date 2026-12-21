package equations;

/**
 * Balayage : cherche un petit intervalle [a ; b] où f change de signe.
 *
 * @author lou
 */
public class Balayage {

    private Fonction f;
    private double a;
    private double b;

    public Balayage(Fonction f) {
        this.f = f;
    }

    /** Découpe [debut ; fin] en n morceaux. Renvoie true si f change de signe. */
    public boolean chercher(double debut, double fin, int n) {
        double pas = (fin - debut) / n;
        for (int i = 0; i < n; i++) {
            a = debut + i * pas;
            b = debut + (i + 1) * pas;
            if (f.valeur(a) * f.valeur(b) <= 0) {
                return true;
            }
        }
        return false;
    }

    public double getA() {
        return a;
    }

    public double getB() {
        return b;
    }
}
