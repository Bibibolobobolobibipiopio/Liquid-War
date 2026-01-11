package org.openjfx.model;

import java.util.HashSet;
import java.util.Set;

/**
 * Représente le plateau de jeu.
 */
public class Board {
    private Particle[][] tab;
    private int width;
    private int height;
    private Set<Wall> walls;


    /**
     * Construit un tableau en fonction de la largeur et de la hauteur.
     * @param width la largeur du board
     * @param height la hauteur du board
     */
    public Board(int width, int height){
        this.width = width;
        this.height = height;
        this.tab =new Particle[width][height];
        this.walls = new HashSet<>();
    }


    /**
     * Construit un tableau à partir d'une grille de particules.
     * @param tab la grille de particules
     */
    public Board(Particle[][] tab){
        this.tab = tab;
        this.walls = new HashSet<>();
    }


    /**
     * Vérifie si les coordonnées données sont dans les limites du plateau.
     * @param x coordonnée x
     * @param y coordonnée y
     * @return true si dans les limites, false sinon
     */
    public boolean isInBounds(int x, int y){
        return x >= 0 && x < getGridWidth()
            && y >= 0 && y < getGridHeight();
    }


    /**
     * Vérifie si une cellule est libre (dans les limites, pas un mur, et vide).
     * @param x coordonnée x
     * @param y coordonnée y
     * @return true si libre, false sinon
     */
    public boolean isAvailable(int x, int y){
        return isInBounds(x, y)&& !isWall(x, y) && this.getParticleAt(x, y) == null;
    }


    /**
     * Récupère la couleur de la particule aux coordonnées données.
     * @param x coordonnée x
     * @param y coordonnée y
     * @return la TeamColor, ou null s'il n'y a pas de particule
     */
    public TeamColor getColorAt(int x, int y){
        if(tab[x][y] == null) return null;
        return tab[x][y].getColor();
    }


    /**
     * Récupère la particule aux coordonnées données.
     * @param x coordonnée x
     * @param y coordonnée y
     * @return la Particule, ou null si hors limites ou vide
     */
    public Particle getParticleAt(int x, int y){
        if(x >=0 && x < getGridWidth() && y >=0 && y <getGridHeight()){
            return tab[x][y];
        }
        return null;
    }


    /**
     * Récupère la largeur du plateau (nombre de colonnes).
     * @return largeur
     */
    public int getGridWidth(){
        return tab.length;
    }

    /**
     * Récupère la hauteur du plateau (nombre de lignes).
     * @return hauteur
     */
    public int getGridHeight(){
        if(tab != null && tab.length > 0){
            return tab[0].length;
        }else{
            return 0;
        }
    }
    

    /**
     * Place une particule aux coordonnées données si ce n'est pas un mur et si dans les limites.
     * @param x coordonnée x
     * @param y coordonnée y
     * @param particle la Particule à placer
     */
    public void setParticleAt(int x, int y, Particle particle){
        if(x >= 0 && x < getGridWidth() && y >= 0 && y < getGridHeight() && !isWall(x, y)){
            tab[x][y] = particle;
        }
    }
    

    /**
     * Récupère la grille de particules.
     * @return grille de particules
     */
    public Particle[][] getGrid() {
        return tab;
    }


    /**
     * Ajoute un mur aux coordonnées données si dans les limites.
     * @param x coordonnée x
     * @param y coordonnée y
     * @return true si mur ajouté, false sinon
     */
    public boolean addWall(int x, int y){
        if(isInBounds(x, y)){
            walls.add(new Wall(x, y));
            tab[x][y] = null;
            return true;
        }
        return false;
    }


    /**
     * Vérifie si les coordonnées données correspondent à un mur.
     * @param x coordonnée x
     * @param y coordonnée y
     * @return true si mur, false sinon
     */
    public boolean isWall(int x, int y){
        return walls.contains(new Wall(x, y));
    }


    /**
     * Retourne une copie de l'ensemble de toutes les positions de murs.
     * @return HashSet d'objets Wall
     */
    public Set<Wall> getWalls(){
        return new HashSet<>(walls);
    }
}
