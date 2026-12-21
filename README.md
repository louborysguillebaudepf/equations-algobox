# Résolution numérique d'une équation avec AlgoBox

Projet du TP « Utiliser GitHub pour gérer et suivre un projet informatique » (2A).

Auteur : Lou BORYS-GUILLEBAUD

## Contexte

Une sphère de rayon 1 m et de densité 0.6 flotte sur l'eau. D'après le principe d'Archimède, la hauteur
immergée `x` (en m) vérifie :

    F1(x) = x^3 - 3x^2 + 2.4 = 0,   avec 0 < x < 2

On cherche une valeur approchée de la solution avec des méthodes numériques.

## Objectifs

- localiser la solution par balayage ;
- la calculer par dichotomie, puis par la méthode de Newton ;
- comparer le nombre d'itérations des deux méthodes ;
- suivre le développement avec Git et GitHub.

## Fonctionnalités réalisées

| Fichier | Rôle | Données à saisir |
|---|---|---|
| `src/balayage.algo` | trace F1 et trouve un intervalle où F1 change de signe | aucune |
| `src/dichotomie.algo` | solution par dichotomie, avec contrôle du changement de signe | `a`, `b`, `eps` |
| `src/newton.algo` | solution par Newton, avec contrôle de la dérivée nulle et du nombre d'itérations | `x0`, `eps` |
| `src/comparaison.algo` | tableau du nombre d'itérations pour `eps` = 10^-1 à 10^-8 | aucune |

## Technologies utilisées

- AlgoBox 1.1.1 (https://www.xm1math.net/algobox/)
- Git et GitHub

## Ouvrir et exécuter

1. Installer AlgoBox.
2. Récupérer le projet : bouton **Code > Download ZIP**, ou `git clone` suivi de l'adresse du dépôt.
3. Ouvrir un fichier du dossier `src/` : clic droit sur le fichier, **Ouvrir avec > AlgoBox**.
4. Cliquer sur **Tester**, puis sur **Lancer Algorithme**.
5. Saisir les valeurs demandées dans la console, avec un point comme séparateur décimal (`0.001`).

La fenêtre **Ouvrir** d'AlgoBox ne montre que les fichiers `.alg`. Si « Ouvrir avec » ne fonctionne pas,
faire une copie du fichier et remplacer l'extension `.algo` par `.alg` : le contenu est identique.

## Exemples de test

| Programme | Saisie | Résultat attendu |
|---|---|---|
| balayage | - | changement de signe entre 1.1 et 1.2 |
| dichotomie | a = 1, b = 2, eps = 0.000001 | 1.1341376 en 20 itérations |
| dichotomie | a = 0, b = 1, eps = 0.001 | erreur : même signe |
| newton | x0 = 1, eps = 0.000001 | 1.1341378 en 3 itérations |
| newton | x0 = 0, eps = 0.000001 | erreur : dérivée nulle |
| newton | x0 = 0.1, eps = 0.000001 | 2.6610819, signalé hors de [0;2] |

Les captures de ces tests sont dans le dossier `captures/`.
