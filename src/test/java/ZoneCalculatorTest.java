import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openjfx.model.Board;
import org.openjfx.model.TeamColor;
import org.openjfx.model.Particle;
import org.openjfx.util.ZoneCalculator;

public class ZoneCalculatorTest {
    private Board board;
    private ZoneCalculator calc;

    @BeforeEach
    public void setUp(){
        board = new Board(10,10);
        calc = new ZoneCalculator(board);
    }

    @Test
    public void testNoParticle(){
        int size = calc.zoneSize(0, 0);
        assertEquals(0, size);
    }

    @Test
    public void testSizeTwo(){
        board.setParticleAt(0,0,new Particle(TeamColor.BLUE));
        board.setParticleAt(0,1,new Particle(TeamColor.BLUE));

        int size = calc.zoneSize(0,0);
        assertEquals(2, size);
    }

    @Test
    public void testTwoAdjacentTeams(){
        board.setParticleAt(0,0,new Particle(TeamColor.RED));
        board.setParticleAt(0,1,new Particle(TeamColor.RED));
        board.setParticleAt(1,0,new Particle(TeamColor.BLUE));
        board.setParticleAt(1,1,new Particle(TeamColor.BLUE));
        
        int redSize = calc.zoneSize(0, 0);
        int blueSize = calc.zoneSize(1, 0);
        
        assertEquals(2, redSize);
        assertEquals(2, blueSize);
    }

    @Test
    public void testOutOfBounds(){
        int size = calc.zoneSize(-10, -10);
        assertEquals(0, size);
        
        size = calc.zoneSize(10, 10);
        assertEquals(0, size);
    }

    @Test
    public void testAreInSameZone(){
        board.setParticleAt(5, 5, new Particle(TeamColor.RED));
        assertTrue(calc.areInSameZone(5, 5, 5,5));
    }
}
