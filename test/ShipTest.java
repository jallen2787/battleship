import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;


public class ShipTest {
    private Ship carrier;
    private Ship destroyer;
    
    @BeforeEach
    public void setUp() {
        carrier = new Ship("Carrier", 5);
        destroyer = new Ship("Destroyer", 2);
    }
    
    @Test
    public void testShipCreation() {
        assertEquals("Carrier", carrier.getName());
        assertEquals(5, carrier.getSize());
        assertEquals(0, carrier.getHits());
        assertFalse(carrier.isSunk());
    }
    
    @Test
    public void testAddPosition() {
        Position pos1 = new Position(0, 0);
        Position pos2 = new Position(0, 1);
        
        carrier.addPosition(pos1);
        carrier.addPosition(pos2);
        
        assertTrue(carrier.occupiesPosition(pos1));
        assertTrue(carrier.occupiesPosition(pos2));
    }
    
    @Test
    public void testShipHit() {
        destroyer.hit();
        assertEquals(1, destroyer.getHits());
        assertFalse(destroyer.isSunk());
        
        destroyer.hit();
        assertEquals(2, destroyer.getHits());
        assertTrue(destroyer.isSunk());
    }
    
    @Test
    public void testShipNotSunkBeforeAllHits() {
        carrier.hit();
        carrier.hit();
        carrier.hit();
        carrier.hit();
        
        assertEquals(4, carrier.getHits());
        assertFalse(carrier.isSunk());
    }
    
    @Test
    public void testShipSunkAfterAllHits() {
        for (int i = 0; i < 5; i++) {
            carrier.hit();
        }
        
        assertTrue(carrier.isSunk());
        assertEquals(5, carrier.getHits());
    }
    
    @Test
    public void testOccupiesPosition() {
        Position pos = new Position(3, 3);
        assertFalse(destroyer.occupiesPosition(pos));
        
        destroyer.addPosition(pos);
        assertTrue(destroyer.occupiesPosition(pos));
    }
    
    @Test
    public void testToString() {
        assertEquals("Carrier (5 spaces)", carrier.toString());
    }
}