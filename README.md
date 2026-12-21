# Résolution numérique d'une équation en Java

Projet du TP « Utiliser GitHub pour gérer et suivre un projet informatique » (2A).

Auteur : Lou BORYS-GUILLEBAUD

## Contexte

Une sphère de rayon 1 m et de densité d flotte sur l'eau. D'après le principe d'Archimède, la hauteur
immergée `x` (en m) vérifie :

    f(x) = x^3 - 3x^2 + 4d = 0,   avec 0 < x < 2

On cherche une valeur approchée de la solution avec des méthodes numériques. Par défaut, d = 0.6.

## Objectifs

- localiser la solution par balayage ;
- la calculer par dichotomie, puis par la méthode de Newton ;
- comparer le nombre d'itérations des deux méthodes ;
- suivre le développement avec Git et GitHub.

## Fonctionnalités réalisées

Le programme affiche un menu : balayage, dichotomie, Newton, comparaison et changement de la densité.
Les saisies sont contrôlées : texte, valeur hors limites, virgule ou point décimal.

| Classe (`src/equations/`) | Rôle |
|---|---|
| `Main` | menu, saisies et affichage |
| `Fonction` | la fonction f et sa dérivée, pour une densité donnée |
| `Balayage` | intervalle où f change de signe |
| `Dichotomie` | solution par dichotomie, avec contrôle du changement de signe |
| `Newton` | solution par Newton, avec contrôle de la dérivée nulle et du nombre d'itérations |

La version 1.0 du projet était écrite avec AlgoBox. Ses programmes `.algo` sont toujours dans `src/`,
et leurs captures dans `captures/`.

## Technologies utilisées

- Java (JDK 17 ou plus récent)
- NetBeans, projet Java avec Ant
- AlgoBox 1.1.1 pour la première version
- Git et GitHub

## Ouvrir et exécuter

Version Java :

1. Récupérer le projet : bouton **Code > Download ZIP**, ou `git clone` suivi de l'adresse du dépôt.
2. Dans NetBeans : **File > Open Project**, puis choisir le dossier du projet.
3. Cliquer sur **Run Project** (triangle vert).
4. Taper le numéro du menu, puis les valeurs demandées, dans la fenêtre **Output**.

Le fichier `nbproject/build-impl.xml` n'est pas dans le dépôt : NetBeans le crée à l'ouverture du projet.

Version AlgoBox : clic droit sur un fichier `.algo`, **Ouvrir avec > AlgoBox**, puis **Tester** et
**Lancer Algorithme**. Si besoin, faire une copie du fichier avec l'extension `.alg`.

## Exemples de test (d = 0.6)

| Menu | Saisie | Résultat attendu |
|---|---|---|
| 1 | - | changement de signe entre 1.1 et 1.2 |
| 2 | a = 1, b = 2, eps = 0.000001 | 1.13413763 en 20 itérations |
| 2 | a = 0, b = 1, eps = 0.001 | erreur : même signe |
| 3 | x0 = 1, eps = 0.000001 | 1.13413785 en 3 itérations |
| 3 | x0 = 0, eps = 0.000001 | erreur : dérivée nulle |
| 3 | x0 = 0.1, eps = 0.000001 | 2.66108190, signalé hors de [0 ; 2] |
