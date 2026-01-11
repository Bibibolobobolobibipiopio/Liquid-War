package org.openjfx.view;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;


/**
 * Vue JavaFX représentant le menu principal du jeu Liquid War.
 * Permet de lancer une partie ou de quitter l'application.
 */
public class MenuView extends BorderPane{
    /** Bouton pour lancer une partie. */
    private Button play;
    /** Bouton pour quitter l'application. */
    private Button quit;

    /**
     * Construit la vue du menu principal avec les boutons "JOUER" et "QUITTER".
     */
    public MenuView(){        
        VBox container = new VBox(20);
        container.setAlignment(Pos.CENTER);
    
        Text title = new Text("LIQUID WAR");
        title.setFont(new Font("Arial", 80));

        play = new Button("JOUER");
        play.setFont(new Font("Arial", 24));
        play.setPrefWidth(200);
        play.setPrefHeight(60);

        quit = new Button("QUITTER");
        quit.setFont(new Font("Arial", 24));
        quit.setPrefWidth(200);
        quit.setPrefHeight(60);

        container.getChildren().addAll(title, play, quit);
        setCenter(container);
    }

    /**
     * Retourne le bouton permettant de lancer une partie.
     * @return le bouton "JOUER"
     */
    public Button getPlayButton(){
        return play;
    }

    /**
     * Retourne le bouton permettant de quitter l'application.
     * @return le bouton "QUITTER"
     */
    public Button getQuitButton(){
        return quit;
    }
}