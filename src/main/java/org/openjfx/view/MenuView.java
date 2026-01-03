package org.openjfx.view;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

public class MenuView extends BorderPane{
    
    private Button play;
    private Button quit;
    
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
    
    public Button getPlayButton(){
        return play;
    }
    
    public Button getQuitButton(){
        return quit;
    }
}