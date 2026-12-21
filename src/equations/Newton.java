package equations;

/**
 * Méthode de Newton : suit la tangente à la courbe à chaque étape.
 *
 * @author lou
 */
public class Newton {

    private static final int MAX_ITERATIONS = 50;
    private static final double DERIVEE_MIN = 1e-9;

    private Fonction f;
    private double solution;
    private int iterations;

    public Newton(Fonction f) {
        this.f = f;
    }

    /** Renvoie false si la dérivée s'annule ou si la méthode ne converge pas. */
    public boolean resoudre(double x0, double eps) {
        double x = x0;
        double ecart = eps + 1;
        iterations = 0;
        while (ecart > eps && iterations < MAX_ITERATIONS) {
            double d = f.derivee(x);
            if (Math.abs(d) < DERIVEE_MIN) {
                return false; // tangente horizontale : division impossible
            }
            double suivant = x - f.valeur(x) / d;
            ecart = Math.abs(suivant - x);
            x = suivant;
            iterations++;
        }
        solution = x;
        return ecart <= eps;
    }

    /** La hauteur immergée doit être comprise entre 0 et 2 m. */
    public boolean aUnSensPhysique() {
        return solution >= 0 && solution <= 2;
    }

    public double getSolution() {
        return solution;
    }

    public int getIterations() {
        return iterations;
    }
}
