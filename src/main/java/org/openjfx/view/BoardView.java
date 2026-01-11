package org.openjfx.view;

import org.openjfx.model.Board;
import org.openjfx.model.Particle;

import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;

/**
 * Vue JavaFX représentant le plateau de jeu sous forme de grille.
 * Affiche les murs et les particules selon l'état du modèle Board.
 */
public class BoardView extends GridPane{
    /** Le modèle du plateau de jeu affiché. */
    private Board board;
    public final static double pixelSize = 10;

    /**
     * Construit la vue du plateau à partir d'un modèle Board.
     * @param board le plateau de jeu à afficher
     */
    public BoardView(Board board){
        this.board = board;
        initialiseBoard();
    }

    /**
     * Initialise et affiche la grille du plateau.
     */
    private void initialiseBoard(){
        setMinSize(board.getGridWidth() * 10, board.getGridHeight() * 10);
        setMaxSize(board.getGridWidth() * 10, board.getGridHeight() * 10);
        // setAlignment(Pos.CENTER);
        setGridLinesVisible(true);
        int particuleCount = 0;
        int totalEnergy = 0;
        int redTeam = 0;
        for(int x = 0; x < board.getGridWidth(); x++){
            for(int y = 0; y < board.getGridHeight(); y++){
                StackPane v;
                if(board.isWall(x, y)){
                    v = new StackPane();
                    v.setMinSize(10, 10);
                    v.setMaxSize(10, 10);
                    v.setStyle("-fx-background-color: #222222;");
                }else{
                    Particle p = board.getParticleAt(x, y);
                    v = new ParticleView(p);
                    if(p != null){
                        particuleCount++;
                        totalEnergy += p.getEnergy();
                    }
                }
                this.add(v, y, x);
            }
        }
        // System.out.println("Nombre de particules: " + particuleCount);
        // System.out.println("Total énergie: " + totalEnergy);
    }

    /**
     * Met à jour l'affichage du plateau (rafraîchit la grille).
     */
    public void update(){
        initialiseBoard();
    }

    /**
     * Retourne le modèle Board associé à cette vue.
     * @return le plateau de jeu
     */
    public Board getBoard(){
        return board;
    }
}
