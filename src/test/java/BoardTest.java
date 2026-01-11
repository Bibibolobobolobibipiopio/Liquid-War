import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.openjfx.model.Board;
import org.openjfx.model.Particle;
import org.openjfx.model.TeamColor;

public class BoardTest{

    @Test
    public void testBoardInitialization(){
        Board board = new Board(10, 20);
        assertEquals(10, board.getGridWidth());
        assertEquals(20, board.getGridHeight());
    }

    @Test
    public void testIsInBounds(){
        Board board = new Board(10, 10);
        assertTrue(board.isInBounds(0, 0));
        assertTrue(board.isInBounds(9, 9));
        assertFalse(board.isInBounds(-1, 0));
        assertFalse(board.isInBounds(0, -1));
        assertFalse(board.isInBounds(10, 0));
        assertFalse(board.isInBounds(0, 10));
    }

    @Test
    public void testSetAndGetParticle(){
        Board board = new Board(10, 10);
        Particle p = new Particle(TeamColor.RED, 100);
        
        board.setParticleAt(5, 5, p);
        
        assertEquals(p, board.getParticleAt(5, 5));
        assertEquals(TeamColor.RED, board.getColorAt(5, 5));
    }

    @Test
    public void testAddWall(){
        Board board = new Board(10, 10);
        
        assertFalse(board.isWall(2, 2));
        board.addWall(2, 2);
        assertTrue(board.isWall(2, 2));
    }

    @Test
    public void testIsAvailable(){
        Board board = new Board(10, 10);
        
        //vide
        assertTrue(board.isAvailable(3, 3));
        
        //mur
        board.addWall(3, 3);
        assertFalse(board.isAvailable(3, 3));
        
        //particule
        board.setParticleAt(4, 4, new Particle(TeamColor.BLUE, 100));
        assertFalse(board.isAvailable(4, 4));
        
        //pas dans les limites
        assertFalse(board.isAvailable(-1, -1));
    }
}
