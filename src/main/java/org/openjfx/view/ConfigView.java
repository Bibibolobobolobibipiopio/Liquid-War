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
 * Vue JavaFX pour la configuration de la partie : choix du nombre de joueurs, de bots et de leur type.
 */
public class ConfigView extends BorderPane{
    /** Bouton pour lancer la partie. */
    private Button startButton;
    /** Bouton pour revenir au menu précédent. */
    private Button backButton;
    /** Sélecteur du nombre de bots. */
    private ComboBox<Integer> nbBots;
    /** Sélecteur du nombre de joueurs. */
    private ComboBox<Integer> nbPlayers;
    /** Conteneur des sélecteurs de type de bot. */
    private VBox botConfigContainer;
    /** Liste des ComboBox pour choisir le type de chaque bot. */
    private List<ComboBox<String>> botType;

    /**
     * Construit la vue de configuration de partie (nombre de joueurs, de bots et leur type).
     */
    public ConfigView(){
        VBox mainContainer = new VBox(20);
        mainContainer.setAlignment(Pos.CENTER);

        Label title = new Label("Configuration de la partie");
        title.setFont(new Font("Arial", 40));

        HBox nbPlayerBox = new HBox(10);
        nbPlayerBox.setAlignment(Pos.CENTER);
        Label labelNbPlayer = new Label("Nombre de joueurs :");
        nbPlayers = new ComboBox<>();
        nbPlayers.getItems().addAll(1, 2);
        nbPlayers.setValue(1);
        nbPlayerBox.getChildren().addAll(labelNbPlayer, nbPlayers);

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
        nbPlayers.setOnAction(e -> updateBotSelectors());

        startButton = new Button("LANCER");
        startButton.setFont(new Font("Arial", 20));
        
        backButton = new Button("RETOUR");

        mainContainer.getChildren().addAll(title,nbPlayerBox, nbBotBox, botConfigContainer, startButton, backButton);
        setCenter(mainContainer);
    }

    /**
     * Met à jour dynamiquement les sélecteurs de type de bot selon le nombre de joueurs et de bots choisis.
     * Si 2 joueurs, seuls les bots Vert et Jaune sont proposés.
     */
    private void updateBotSelectors(){
        botConfigContainer.getChildren().clear();
        botType.clear();
    /*
        int nbPlayersValue = nbPlayers.getValue();
        int count = nbBots.getValue();
        String[] colors = {"Bleu", "Vert", "Jaune"};

        //si on a 2 joueurs on limite à 2 bots max (vert et jaune)
        if(nbPlayersValue == 2){
            if(count > 2){
                nbBots.setValue(2);
                count = 2;
            }
            //on skip le bot bleu, on commence direct à vert
            for(int i = 1;i <= count;i++){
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
        }else{
            //si y a qu'un joueur oon propose les 3 bots
            for(int i = 0; i < count; i++){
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
        */

        // if(nbBots.getItems().size() < 3 && nbPlayers.getValue() == 1){
        //     nbBots.getItems().add(3);
        //     nbBots.setValue(3);
        // }
        int count = nbBots.getValue();
        //1er bot : bleu, 2eme : vert, 3eme : jaune
        String[] colors = {"Bleu", "Vert", "Jaune"};
        
        for(int i = 0; i<count; i++){
            if(nbPlayers.getValue() == 2 && i == 0){
                i++;
            }
            if(nbPlayers.getValue() == 2 && nbBots.getValue() == 3){
                nbBots.setValue(2);
                continue;
            }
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

    /**
     * Retourne le nombre de joueurs sélectionné.
     * @return nombre de joueurs
     */
    public int getNbPlayers(){
        return nbPlayers.getValue();
    }
}
