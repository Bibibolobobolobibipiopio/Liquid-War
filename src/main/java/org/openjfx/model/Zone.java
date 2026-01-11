package org.openjfx.model;

import java.util.EnumMap;
import java.util.Map;

/**
 * Représente une zone (région) du plateau, qui peut avoir une couleur, une taille et des zones adjacentes.
 * Sert à regrouper des cases et à gérer la logique basée sur les zones.
 */
public class Zone {
    /** Coordonnée x (colonne) du coin supérieur gauche de la zone. */
    private int x;
    /** Coordonnée y (ligne) du coin supérieur gauche de la zone. */
    private int y;
    /** Taille (largeur et hauteur) de la zone. */
    private int size;
    /** Couleur (équipe) associée à la zone. */
    private TeamColor color;
    /** Vrai si cette zone est un mur. */
    private boolean isWall;
    /** Carte des zones adjacentes par direction. */
    private Map<Direction,Zone> adjacentZones;

    /**
     * Construit une zone avec l'identifiant, la position et la taille donnés.
     * @param id identifiant de la zone
     * @param x coordonnée x (colonne)
     * @param y coordonnée y (ligne)
     * @param size taille de la zone
     */
    public Zone(int id, int x, int y, int size) {
        this.x = x;
        this.y = y;
        this.size = size;
        this.isWall = false;
        this.adjacentZones = new EnumMap<>(Direction.class);
    }

    /**
     * Retourne la coordonnée x du coin supérieur gauche de la zone.
     * @return la coordonnée x
     */
    public int getX(){ 
        return this.x; 
    }

    /**
     * Retourne la coordonnée y du coin supérieur gauche de la zone.
     * @return la coordonnée y
     */
    public int getY(){ 
        return this.y;
    }

    /**
     * Retourne la taille de la zone.
     * @return la taille
     */
    public int getSize(){ 
        return this.size;
    }

    /**
     * Retourne la couleur de la zone.
     * @return la couleur de l'équipe
     */
    public TeamColor getColor(){
        return this.color;
    }

    /**
     * Définit la couleur de la zone.
     * @param newColor la nouvelle couleur d'équipe
     */
    public void setColor(TeamColor newColor){ 
        this.color = newColor;
    }

    /**
     * Retourne vrai si cette zone est un mur.
     * @return vrai si mur, faux sinon
     */
    public boolean isWall(){
        return isWall;
    }

    /**
     * Ajoute une zone adjacente dans la direction donnée.
     * @param dir la direction
     * @param zone la zone adjacente
     */
    public void addAdjacentZones(Direction dir, Zone zone){
        adjacentZones.put(dir, zone);
    }

    /**
     * Retourne une copie de la carte des zones adjacentes.
     * @return une carte direction, zone adjacente
     */
    public Map<Direction, Zone> getAdjacentZones(){
        return new EnumMap<>(adjacentZones);
    }

    /**
     * Vérifie si le point (px, py) est contenu dans cette zone.
     * @param px la coordonnée x à tester
     * @param py la coordonnée y à tester
     * @return vrai si le point est dans la zone, faux sinon
     */
    public boolean contains(int px, int py){
        return px >=x && px <x+size && py >=y && py <y+size;
    }
}