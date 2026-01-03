package org.openjfx.view;

import java.util.HashMap;
import java.util.Map;

import org.openjfx.model.Board;
import org.openjfx.model.TeamColor;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

public class ScorePanel extends VBox{
    public ScorePanel(){
        setMinWidth(200);
        setMaxWidth(200);
        setPadding(new Insets(30));
    }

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