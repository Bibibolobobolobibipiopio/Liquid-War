import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.openjfx.model.Particle;
import org.openjfx.model.TeamColor;

public class ParticleTest{

    @Test
    public void testParticleInitialization(){
        Particle p = new Particle(TeamColor.RED);
        assertEquals(TeamColor.RED, p.getColor());
        assertEquals(100, p.getEnergy(), "100 par défaut");
    }

    @Test
    public void testParticleCustomEnergy(){
        Particle p = new Particle(TeamColor.BLUE, 50);
        assertEquals(TeamColor.BLUE, p.getColor());
        assertEquals(50, p.getEnergy());
    }

    @Test
    public void testAttackReducesEnergy(){
        Particle attacker = new Particle(TeamColor.RED); // 100
        Particle victim = new Particle(TeamColor.BLUE);  // 100

        attacker.attack(victim);

        //+5
        assertEquals(105, attacker.getEnergy());
        //-5
        assertEquals(95, victim.getEnergy());
    }

    @Test
    public void testConversion() {
        Particle attacker = new Particle(TeamColor.RED); // 100
        Particle victim = new Particle(TeamColor.BLUE, 35);

        attacker.attack(victim); 
        assertEquals(30, victim.getEnergy());
        assertEquals(TeamColor.RED, victim.getColor(), "Cible devient rouge");
    }

    @Test
    public void testRegen(){
        Particle healer = new Particle(TeamColor.RED, 100);
        Particle patient = new Particle(TeamColor.RED, 50);

        healer.regen(patient);

        //healer perd 5
        //patient gagne 5
        assertEquals(95, healer.getEnergy());
        assertEquals(55, patient.getEnergy());
    }

    @Test
    public void testRegenCap() {
        Particle healer = new Particle(TeamColor.RED, 100);
        Particle patient = new Particle(TeamColor.RED, 98); 

        healer.regen(patient);
    }
}