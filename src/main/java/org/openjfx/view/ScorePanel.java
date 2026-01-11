package org.openjfx.view;

import java.util.HashMap;
import java.util.Map;

import org.openjfx.model.Board;
import org.openjfx.model.TeamColor;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;


/**
 * Panneau d'affichage des scores pour chaque équipe sur le côté du plateau.
 * Affiche le nombre de particules par couleur/équipe.
 */
public class ScorePanel extends VBox{

    /**
     * Construit le panneau de score avec une largeur fixe et un padding.
     */
    public ScorePanel(){
        setMinWidth(200);
        setMaxWidth(200);
        setPadding(new Insets(30));
    }

    /**
     * Met à jour l'affichage des scores à partir de l'état du plateau.
     * @param board le plateau de jeu à analyser
     */
    public void update(Board board){
        Map<TeamColor, Integer> counts = getTeamCounts(board);
        getChildren().clear();
        for(Map.Entry<TeamColor, Integer> e :counts.entrySet()){
            TeamColor c = e.getKey();
            int n = e.getValue();
            Label l = new Label(c.name() + " : " + n);
            l.setFont(new Font(12));
            l.setMinWidth(100);
            getChildren().add(l);
        }
    }

    /**
     * Calcule le nombre de particules pour chaque équipe sur le plateau.
     * @param board le plateau de jeu à analyser
     * @return une map associant chaque couleur/équipe à son nombre de particules
     */
    private Map<TeamColor,Integer> getTeamCounts(Board board){
        Map<TeamColor,Integer> counts = new HashMap<>();
        for(int x = 0; x <board.getGridWidth(); x++){
            for(int y = 0; y <board.getGridHeight(); y++){
                if(board.getParticleAt(x, y) != null){
                    TeamColor c = board.getParticleAt(x, y).getColor();
                    counts.put(c, counts.getOrDefault(c, 0) + 1);
                }
            }
        }
        return counts;
    }
}