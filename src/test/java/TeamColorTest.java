import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.openjfx.model.TeamColor;

public class TeamColorTest{

    @Test
    public void testEnumValues(){
        assertEquals(4, TeamColor.values().length);
        assertEquals(TeamColor.RED, TeamColor.valueOf("RED"));
        assertEquals(TeamColor.GREEN, TeamColor.valueOf("GREEN"));
        assertEquals(TeamColor.BLUE, TeamColor.valueOf("BLUE"));
        assertEquals(TeamColor.YELLOW, TeamColor.valueOf("YELLOW"));
    }

    @Test
    public void testHexCodes(){
        assertEquals("#FF0000", TeamColor.RED.hex);
        assertEquals("#00FF00", TeamColor.GREEN.hex);
        assertEquals("#0000FF", TeamColor.BLUE.hex);
        assertEquals("#FFFF00", TeamColor.YELLOW.hex);
    }
}
