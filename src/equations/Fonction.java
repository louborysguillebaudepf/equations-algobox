package equations;

/**
 * Fonction f(x) = x^3 - 3x^2 + 4d, où d est la densité de la sphère.
 * La hauteur immergée x d'une sphère de rayon 1 m vérifie f(x) = 0.
 *
 * @author lou
 */
public class Fonction {

    private double densite;

    public Fonction(double densite) {
        this.densite = densite;
    }

    public double getDensite() {
        return densite;
    }

    /** Valeur de f en x. */
    public double valeur(double x) {
        return x * x * x - 3 * x * x + 4 * densite;
    }

    /** Dérivée de f en x : f'(x) = 3x^2 - 6x. */
    public double derivee(double x) {
        return 3 * x * x - 6 * x;
    }

    @Override
    public String toString() {
        return "f(x) = x^3 - 3x^2 + 4*" + densite;
    }
}
