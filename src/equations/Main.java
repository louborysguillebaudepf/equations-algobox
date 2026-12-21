package equations;

import java.util.Locale;
import java.util.Scanner;

/**
 * Programme principal : menu pour utiliser les trois méthodes.
 *
 * @author lou
 */
public class Main {

    private static Scanner clavier = new Scanner(System.in);

    public static void main(String[] args) {
        Fonction f = new Fonction(0.6);
        int choix = -1;
        while (choix != 0) {
            System.out.println();
            System.out.println("Hauteur immergée d'une sphère : " + f);
            System.out.println("1 - Balayage");
            System.out.println("2 - Dichotomie");
            System.out.println("3 - Newton");
            System.out.println("4 - Comparaison");
            System.out.println("5 - Changer la densité");
            System.out.println("0 - Quitter");
            choix = (int) lireNombre("Votre choix : ", 0, 5);
            switch (choix) {
                case 1:
                    balayage(f);
                    break;
                case 2:
                    dichotomie(f);
                    break;
                case 3:
                    newton(f);
                    break;
                case 4:
                    comparaison(f);
                    break;
                case 5:
                    f = new Fonction(lireNombre("Densité (0.01 à 0.99) : ", 0.01, 0.99));
                    break;
                default:
                    System.out.println("Au revoir");
            }
        }
    }

    private static void balayage(Fonction f) {
        Balayage methode = new Balayage(f);
        if (methode.chercher(0, 2, 20)) {
            System.out.println("Changement de signe entre " + format(methode.getA(), 1)
                    + " et " + format(methode.getB(), 1));
        } else {
            System.out.println("Aucun changement de signe sur [0 ; 2]");
        }
    }

    private static void dichotomie(Fonction f) {
        double a = lireNombre("a = ", 0, 2);
        double b = lireNombre("b = ", a, 2);
        double eps = lireNombre("eps = ", 1e-12, 1);
        Dichotomie methode = new Dichotomie(f);
        if (methode.resoudre(a, b, eps)) {
            System.out.println("Solution approchée : " + format(methode.getSolution(), 8));
            System.out.println("Nombre d'itérations : " + methode.getIterations());
        } else {
            System.out.println("Erreur : f(a) et f(b) sont de même signe");
        }
    }

    private static void newton(Fonction f) {
        double x0 = lireNombre("x0 = ", -10, 10);
        double eps = lireNombre("eps = ", 1e-12, 1);
        Newton methode = new Newton(f);
        if (methode.resoudre(x0, eps)) {
            System.out.println("Solution approchée : " + format(methode.getSolution(), 8));
            System.out.println("Nombre d'itérations : " + methode.getIterations());
            if (!methode.aUnSensPhysique()) {
                System.out.println("Attention : solution hors de [0 ; 2], sans sens physique");
            }
        } else {
            System.out.println("Erreur : dérivée nulle ou pas de convergence, choisir un autre x0");
        }
    }

    /** Compare le nombre d'itérations pour eps = 10^-1 à 10^-8. */
    private static void comparaison(Fonction f) {
        // on choisit la moitié de [0 ; 2] qui contient la solution
        double a = 1;
        double b = 2;
        if (f.valeur(a) * f.valeur(b) > 0) {
            a = 0;
            b = 1;
        }
        Dichotomie dichotomie = new Dichotomie(f);
        Newton newton = new Newton(f);
        System.out.println("eps   | dichotomie | Newton");
        for (int k = 1; k <= 8; k++) {
            double eps = Math.pow(10, -k);
            dichotomie.resoudre(a, b, eps);
            newton.resoudre(1, eps);
            System.out.println("10^-" + k + " | " + dichotomie.getIterations()
                    + " | " + newton.getIterations());
        }
        System.out.println("Dichotomie : " + format(dichotomie.getSolution(), 8));
        System.out.println("Newton : " + format(newton.getSolution(), 8));
    }

    /** Lit un nombre entre min et max. Accepte 0.5 et 0,5. Redemande si besoin. */
    private static double lireNombre(String message, double min, double max) {
        while (true) {
            System.out.print(message);
            String texte = clavier.next().replace(',', '.');
            try {
                double nombre = Double.parseDouble(texte);
                if (nombre >= min && nombre <= max) {
                    return nombre;
                }
                System.out.println("Valeur attendue entre " + min + " et " + max);
            } catch (NumberFormatException e) {
                System.out.println("Ce n'est pas un nombre");
            }
        }
    }

    private static String format(double nombre, int decimales) {
        return String.format(Locale.US, "%." + decimales + "f", nombre);
    }
}
