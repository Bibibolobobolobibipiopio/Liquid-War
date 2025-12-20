import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.openjfx.model.Color;
import org.openjfx.model.Particle;

public class ParticleTest{
    @Test
    public void testCreateParticle(){
        Particle p = new Particle(Color.BLUE);
        assertEquals(Color.BLUE, p.getColor());
    }
}