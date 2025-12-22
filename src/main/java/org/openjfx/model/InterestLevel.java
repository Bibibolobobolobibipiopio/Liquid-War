package org.openjfx.model;

public enum InterestLevel {
    MAIN, //direction calculée grâce au gradient
    GOOD, //ça nous rapproche de notre objectif
    ACCEPTABLE, //possible mais le gradient reste le même
    IMPOSSIBLE; //mur ou on s'éloigne du curseur
}
