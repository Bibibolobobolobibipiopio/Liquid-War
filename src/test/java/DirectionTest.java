import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.openjfx.model.Direction;

public class DirectionTest {
    @Test
    public void testDirections(){
        double[][] expected = {
            {-1,2}, //NNW
            {-1,1}, //NW
            {-2,1}, //WNW
            {-2,-1}, //WSW
            {-1,-1}, //SW
            {-1,-2}, //SSW
            {1,-2}, //SSE
            {1,-1}, //SE
            {2,-1}, //ESE
            {2,1}, //ENE
            {1,1}, //NE
            {1,2} //NNE
        };

        Direction[] directions = Direction.values();

        for(int i = 0; i<directions.length; i++){
            Direction dir = directions[i];
            assertEquals(expected[i][0], dir.getX(), dir.name() + "coordonnée x incorrecte");
            assertEquals(expected[i][1], dir.getY(), dir.name() + "coordonnée y incorrecte");
        }
    }
}
