package org.openjfx.model;

/**
 * Enumération des niveaux d'intérêt.
 * Utilisé pour évaluer les mouvements possibles d'une particule.
 */
public enum InterestLevel {
    /**
     * Direction principale calculée à l'aide du gradient.
     */
    MAIN, 
    /**
     * Direction qui rapproche de l'objectif.
     */
    GOOD, 
    /**
     * Mouvement possible mais le gradient reste le même.
     */
    ACCEPTABLE, 
    /**
     * Mouvement impossible (mur ou éloignement du curseur).
     */
    IMPOSSIBLE; 
}
