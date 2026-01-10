package org.openjfx.view;

import java.util.ArrayList;
import java.util.List;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;


/**
 * Vue JavaFX pour la configuration de la partie : choix du nombre de bots et de leur type.
 */
public class ConfigView extends BorderPane{
    /** Bouton pour lancer la partie. */
    private Button startButton;
    /** Bouton pour revenir au menu précédent. */
    private Button backButton;
    /** Sélecteur du nombre de bots. */
    private ComboBox<Integer> nbBots;
    /** Conteneur des sélecteurs de type de bot. */
    private VBox botConfigContainer;
    /** Liste des ComboBox pour choisir le type de chaque bot. */
    private List<ComboBox<String>> botType;

    /**
     * Construit la vue de configuration de partie (nombre et type de bots).
     */
    public ConfigView(){
        VBox mainContainer = new VBox(20);
        mainContainer.setAlignment(Pos.CENTER);

        Label title = new Label("Configuration de la partie");
        title.setFont(new Font("Arial", 40));

        HBox nbBotBox = new HBox(10);
        nbBotBox.setAlignment(Pos.CENTER);
        Label labelNbBot = new Label("Nombre de bots :");
        nbBots = new ComboBox<>();
        nbBots.getItems().addAll(1, 2, 3);
        nbBots.setValue(3);
        nbBotBox.getChildren().addAll(labelNbBot, nbBots);

        botConfigContainer = new VBox(10);
        botConfigContainer.setAlignment(Pos.CENTER);
        botType = new ArrayList<>();

        updateBotSelectors();

        nbBots.setOnAction(e -> updateBotSelectors());

        startButton = new Button("LANCER");
        startButton.setFont(new Font("Arial", 20));
        
        backButton = new Button("RETOUR");

        mainContainer.getChildren().addAll(title, nbBotBox, botConfigContainer, startButton, backButton);
        setCenter(mainContainer);
    }

    private void updateBotSelectors(){
        botConfigContainer.getChildren().clear();
        botType.clear();
        int count = nbBots.getValue();

        //1er bot : bleu, 2eme : vert, 3eme : jaune
        String[] colors = {"Bleu", "Vert", "Jaune"};
        
        for(int i = 0; i<count; i++){
            HBox row = new HBox(10);
            row.setAlignment(Pos.CENTER);
            Label label = new Label("Bot " + colors[i] + " :");
            ComboBox<String> typeSelector = new ComboBox<>();
            typeSelector.getItems().addAll("Intelligent", "Aléatoire", "Fixe");
            typeSelector.setValue("Intelligent");
            
            botType.add(typeSelector);
            row.getChildren().addAll(label, typeSelector);
            botConfigContainer.getChildren().add(row);
        }
    }

    /**
     * Retourne le bouton pour lancer la partie.
     * @return le bouton "LANCER"
     */
    public Button getStartButton() { return startButton; }

    /**
     * Retourne le bouton pour revenir au menu précédent.
     * @return le bouton "RETOUR"
     */
    public Button getBackButton() { return backButton; }
    
    /**
     * Retourne la liste des types de bots sélectionnés ("Intelligent", "Aléatoire", "Fixe").
     * @return liste des types de bots
     */
    public List<String> getBotTypes() {
        List<String> types = new ArrayList<>();
        for(ComboBox<String> cb : botType){
            types.add(cb.getValue());
        }
        return types;
    }
}
