package org.openjfx.util;

import java.util.ArrayList;

import org.openjfx.model.Board;
import org.openjfx.model.Position;
import org.openjfx.model.TeamColor;

public class Gradient{
    
    private Board board;
    private boolean[][] visited;
    private int[][] score;
    private TeamColor color;
    private int cursorX;    //on admet pour l'instant que le curseur pointe sur un seul pixel
    private int cursorY;    //on verra si on fait des cibles plus grandes

    public Gradient(Board board, TeamColor color){
        this.board = board;
        this.visited= new boolean[board.getGridWidth()][board.getGridHeight()];
        this.score = new int[board.getGridWidth()][board.getGridHeight()];
        this.color = color;
        this.cursorX = board.getGridWidth()/2;
        this.cursorY = board.getGridHeight()/2;
        getGradient();
    }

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
        reset();
        if(!board.isInBounds(cursorX, cursorY)){
            return;
        }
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

                if(board.isInBounds(newX, newY)){
                    if(!visited[newX][newY]){
                        list.add(new Pair<Position,Integer>(new Position(newX, newY), currentScore + 1));
                        visited[newX][newY] = true;
                        //if(board.getColorAt(newX, newY) != null && board.getColorAt(newX, newY) == this.color){
                            score[newX][newY] = currentScore + 1;
                        //}
                    }
                }
            }
        }
        
    }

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

    public void print_test(){
        for(int i = 0; i < board.getGridWidth(); i++){
            for(int j = 0; j < board.getGridHeight(); j++){
                if(score[i][j] != Integer.MAX_VALUE){
                    System.out.print(score[i][j] + " ");
                } else {
                    System.out.print("M ");
                }
            }
            System.out.println("");
        }
    }

    public Board getBoard(){
        return this.board;
    }

    public TeamColor getColor(){
        return this.color;
    }

    public int[][] getScore(){
        return this.score;
    }




}
