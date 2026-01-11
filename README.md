# kim-silvestre-projet-cpoo5-25-26

```
cd existing_repo
git remote add origin https://moule.informatique.univ-paris-diderot.fr/silvestl/kim-silvestre-projet-cpoo5-25-26.git
git branch -M main
git push -uf origin main
```

## Compilation et exécution du programme

- Lancer la commande ./gradlew run à la racine du répertoire

## Utilisation des tests

- Lancer la commande ./gradlew test à la racine du répertoire

## Fonctionnalités

- Algorithme de calcul du gradient : à partir d’une position cible, un parcours en largeur (BFS) remplit une matrice score 
avec la distance minimale depuis la cible pour chaque case accessible du plateau, en évitant les murs. 
Ce gradient sert ensuite à guider les particules vers la cible en suivant la direction où la valeur du score diminue. 
- Règles de déplacement : chaque équipe suit son propre gradient, et chaque particule applique localement
la règle d'aller là où le score diminue le plus, ce qui permet un déplacement vers l’objectif de sa couleur.
- Déplacer une cible à la souris : l'interface graphique réagit aux événements souris pour déplacer la cible,
déclenche le recalcul des gradients et des déplacements à chaque frame, et affiche les particules avec une couleur dynamique
sen fonction de l'énergie et leur équipe.
- Implémentation de joueurs contrôlés par algorithmes : chaque bot utilise une des stratégies (fixe, aléatoire, intelligente) pour décider de ses déplacements
à chaque tour, en fonction du gradient et de l’état du plateau.
***