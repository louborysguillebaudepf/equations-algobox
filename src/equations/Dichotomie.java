package equations;

/**
 * Dichotomie : coupe l'intervalle en deux jusqu'à la précision demandée.
 *
 * @author lou
 */
public class Dichotomie {

    private Fonction f;
    private double solution;
    private int iterations;

    public Dichotomie(Fonction f) {
        this.f = f;
    }

    /** Renvoie false si f ne change pas de signe entre a et b. */
    public boolean resoudre(double a, double b, double eps) {
        iterations = 0;
        if (f.valeur(a) * f.valeur(b) > 0) {
            return false;
        }
        while (b - a > eps) {
            double m = (a + b) / 2;
            if (f.valeur(a) * f.valeur(m) <= 0) {
                b = m; // la solution est dans la moitié gauche
            } else {
                a = m; // la solution est dans la moitié droite
            }
            iterations++;
        }
        solution = (a + b) / 2;
        return true;
    }

    public double getSolution() {
        return solution;
    }

    public int getIterations() {
        return iterations;
    }
}
