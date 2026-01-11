package org.openjfx.model;

/**
 * Réprésente une position sur le plateau avec des coordonnées de ligne (i) et de colonne (j).
 * Utile pour les déplacements, la recherche de chemin et les calculs de zone.
 * @param i l'indice de la ligne
 * @param j l'indice de la colonne
 */
public record Position(int i, int j) {
}
