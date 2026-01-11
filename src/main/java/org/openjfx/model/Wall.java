package org.openjfx.model;

/**
 * Représente un mur sur le plateau à une position spécifique (x, y).
 * Utilisé pour marquer les cases infranchissables.
 */
public class Wall { 
    /** La coordonnée x (colonne) du mur. */
    private final int x;
    /** La coordonnée y (ligne) du mur. */
    private final int y;
    
    /**
     * Construit un mur aux coordonnées données.
     * @param x la coordonnée x (colonne)
     * @param y la coordonnée y (ligne)
     */
    public Wall(int x, int y){
        this.x = x;
        this.y = y;
    }
    
    /**
     * Récupère la coordonnée x (colonne) du mur.
     * @return la coordonnée x
     */
    public int getX(){
        return x;
    }
    
    /**
     * Récupère la coordonnée y (ligne) du mur.
     * @return la coordonnée y
     */
    public int getY(){
        return y;
    }

    /**
     * Vérifie si ce mur est égal à un autre objet (mêmes coordonnées).
     * @param o l'objet à comparer
     * @return true si l'autre objet est un Mur avec les mêmes coordonnées
     */
    @Override
    public boolean equals(Object o){
        return (o instanceof Wall w) && x == w.x && y == w.y;
    }

    /**
     * Retourne un code de hachage pour ce mur basé sur ses coordonnées.
     * @return le code de hachage
     */
    @Override
    public int hashCode(){
        return 31 * x + y;
    }
}