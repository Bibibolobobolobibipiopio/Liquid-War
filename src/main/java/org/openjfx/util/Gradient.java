package org.openjfx.util;

import java.util.ArrayList;

import org.openjfx.model.Board;
import org.openjfx.model.Position;
import org.openjfx.model.TeamColor;

/**
 * Calcule et stocke le gradient (distance minimale) depuis un point cible sur le plateau pour une équipe donnée.
 * Sert à guider les déplacements des bots ou du joueur.
 */
public class Gradient{
    
    /** Le plateau de jeu associé. */
    private Board board;
    /** Matrice des cases déjà visitées lors du calcul du gradient. */
    private boolean[][] visited;
    /** Matrice des scores (distance minimale depuis la cible). */
    private int[][] score;
    /** Couleur concernée par ce gradient. */
    private TeamColor color;
    /** Coordonnée x du curseur cible. */
    private int cursorX;    // on admet pour l'instant que le curseur pointe sur un seul pixel
    /** Coordonnée y du curseur cible. */
    private int cursorY;    // on verra si on fait des cibles plus grandes

    /**
     * Construit un gradient pour une équipe, centré au milieu du plateau.
     * @param board le plateau de jeu
     * @param color la couleur
     */
    public Gradient(Board board, TeamColor color){
        this.board = board;
        this.visited= new boolean[board.getGridWidth()][board.getGridHeight()];
        this.score = new int[board.getGridWidth()][board.getGridHeight()];
        this.color = color;
        this.cursorX = board.getGridWidth()/2;
        this.cursorY = board.getGridHeight()/2;
        getGradient();
    }

    /**
     * Construit un gradient pour une équipe, centré sur (x, y).
     * @param board le plateau de jeu
     * @param color la couleur
     * @param x coordonnée x de la cible
     * @param y coordonnée y de la cible
     */
    public Gradient(Board board, TeamColor color, int x, int y){
        this.board = board;
        this.visited= new boolean[board.getGridWidth()][board.getGridHeight()];
        this.score = new int[board.getGridWidth()][board.getGridHeight()];
        this.color = color;
        this.cursorX = x;
        this.cursorY = y;
        getGradient();
    }

    /* jsp pourquoi le record marche plus donc: */
    private class Pair<Position, Integer>{

        private final Position position;
        private final int value;

        public Pair(Position pos, int i){
            this.position = pos;
            this.value = i;
        }

        public Position getPosition() {
            return position;
        }

        public int getValue() {
            return value;
        }

    }

    private void getGradient(){
        if(!board.isInBounds(cursorX, cursorY) || board.isWall(cursorX, cursorY)){
            return;
        }
        reset();
        score[cursorX][cursorY] = 0;
        visited[cursorX][cursorY] = true;

        //faudrait voir quel ordre faire par convention
        int dX[] = {-1, 0, 1, 0};
        int dY[] = {0, 1, 0, -1};
     
        ArrayList<Pair<Position, Integer>> list = new ArrayList<>();
        
        //BFS
        list.add(new Pair<Position,Integer>(new Position(cursorX, cursorY), 0));

        int currentScore = 0;
        while(!list.isEmpty()){
            
            Pair tmp = list.removeFirst();
            Position pos = (Position)tmp.getPosition();
            currentScore = (int)tmp.getValue();

            for(int i = 0; i < 4; i++){
                int newX = pos.i() + dX[i];
                int newY = pos.j() + dY[i];

                if(board.isInBounds(newX, newY) && !board.isWall(newX, newY)){
                    if(!visited[newX][newY]){
                        list.add(new Pair<Position,Integer>(new Position(newX, newY), currentScore + 1));
                        visited[newX][newY] = true;
                        score[newX][newY] = currentScore + 1;
                    }
                }
            }
        }
        
    }

    /**
     * Met à jour la position de la cible et recalcule le gradient.
     * @param x nouvelle coordonnée x de la cible
     * @param y nouvelle coordonnée y de la cible
     */
    public void update(int x, int y){
        this.cursorX = x;
        this.cursorY = y;
        getGradient();
    }

    //ça ira plus vite de faire les deux en même temps
    private void reset(){
        for(int i = 0; i < board.getGridWidth(); i++){
            for(int j = 0; j < board.getGridHeight(); j++){
                score[i][j] = Integer.MAX_VALUE;
                visited[i][j] = false;
            }
        }
    }

    private void resetVisited(){
        for(int i = 0; i < board.getGridWidth(); i++){
            for(int j = 0; j < board.getGridHeight(); j++){
                visited[i][j] = false;
            }
        }
    }

    private void resetScore(){
        for(int i = 0; i < board.getGridWidth(); i++){
            for(int j = 0; j < board.getGridHeight(); j++){
                score[i][j] = Integer.MAX_VALUE;
            }
        }
    }



    /**
     * Retourne le plateau associé à ce gradient.
     * @return le plateau de jeu
     */
    public Board getBoard(){
        return this.board;
    }

    /**
     * Retourne la couleur concernée par ce gradient.
     * @return la couleur
     */
    public TeamColor getColor(){
        return this.color;
    }

    /**
     * Retourne la matrice des scores (distance minimale depuis la cible).
     * @return la matrice des scores
     */
    public int[][] getScore(){
        return this.score;
    }




}
