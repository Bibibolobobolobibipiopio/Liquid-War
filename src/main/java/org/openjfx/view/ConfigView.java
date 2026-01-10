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

public class ConfigView extends BorderPane{
    private Button startButton;
    private Button backButton;
    private ComboBox<Integer> nbBots;
    private VBox botConfigContainer;
    private List<ComboBox<String>> botType;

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

    public Button getStartButton() { return startButton; }
    public Button getBackButton() { return backButton; }
    
    public List<String> getBotTypes() {
        List<String> types = new ArrayList<>();
        for(ComboBox<String> cb : botType){
            types.add(cb.getValue());
        }
        return types;
    }
}
