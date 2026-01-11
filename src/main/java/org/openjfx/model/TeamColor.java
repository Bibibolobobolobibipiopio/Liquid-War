package org.openjfx.model;

import java.awt.Color;

/**
 * Enum qui représente les couleurs d'équipe possibles pour les particules et leurs codes hexadécimaux associés.
 */
public enum TeamColor{

    /** Equipe rouge (#FF0000) */
    RED("#FF0000"),
    /** Equipe verte (#00FF00) */
    GREEN("#00FF00"),
    /** Equipe bleue (#0000FF) */
    BLUE("#0000FF"),
    /** Equipe jaune (#FFFF00) */
    YELLOW("#FFFF00");
    
    /**
     * Le code couleur hexadécimal pour l'équipe.
     */
    public final String hex;

    /**
     * Construit un TeamColor avec le code couleur hexadécimal donné.
     * @param hex le code couleur hexadécimal
     */
    TeamColor(String hex){
        this.hex = hex;
    }

    /**
     * Retourne une chaîne CSS pour JavaFX basée sur la couleur de l'équipe et l'énergie de la particule.
     * La couleur est assombrie proportionnellement à la valeur d'énergie.
     * @param hex le code couleur hexadécimal de base
     * @param energy la valeur d'énergie (0-100)
     * @return une chaîne CSS pour la couleur de fond
     */
    public static String renderedColor(String hex, int energy){
        // if(energy == 100) return "-fx-background-color: " + hex + ";";
        Color c = Color.decode(hex);
        // System.out.println("red init = " + c.getRed());
        // System.out.println("green init= " + c.getGreen());
        // System.out.println("blue init= " + c.getBlue());
        float percentage = (float)energy / 100;
        if(energy >= 100) percentage = 1;
        // System.out.println("percentage = " + percentage);
        int red = (int)(c.getRed() * percentage);
        int green = (int)(c.getGreen() * percentage);
        int blue = (int)(c.getBlue() * percentage);
        // System.out.println("red = " + red);
        // System.out.println("green = " + green);
        // System.out.println("blue = " + blue);
        // System.out.println("energy = " + energy);
        return "-fx-background-color: rgb(" + red + "," + green + "," + blue + ");";

        // float[] hsbvalues = new float[3];
        // Color.RGBtoHSB(red, green, blue, hsbvalues);
        // Color res = Color.getHSBColor(hsbvalues[0], hsbvalues[1] * percentage, hsbvalues[2]);
        // return "-fx-background-color: rgb(" + res.getRed() + "," + res.getGreen() + "," + res.getBlue() + ");";
    }

}
