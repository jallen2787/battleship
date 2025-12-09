import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class PositionTest {
    
    @Test
    public void testPositionCreation() {
        Position pos = new Position(3, 5);
        assertEquals(3, pos.getRow());
        assertEquals(5, pos.getCol());
    }
    
    @Test
    public void testPositionEquality() {
        Position pos1 = new Position(2, 4);
        Position pos2 = new Position(2, 4);
        Position pos3 = new Position(2, 5);
        
        assertEquals(pos1, pos2);
        assertNotEquals(pos1, pos3);
    }
    
    @Test
    public void testPositionHashCode() {
        Position pos1 = new Position(1, 1);
        Position pos2 = new Position(1, 1);
        
        assertEquals(pos1.hashCode(), pos2.hashCode());
    }
    
    @Test
    public void testPositionToString() {
        Position pos = new Position(7, 3);
        assertEquals("(7, 3)", pos.toString());
    }
    
    @Test
    public void testPositionBoundary() {
        Position pos1 = new Position(0, 0);
        Position pos2 = new Position(9, 9);
        
        assertEquals(0, pos1.getRow());
        assertEquals(0, pos1.getCol());
        assertEquals(9, pos2.getRow());
        assertEquals(9, pos2.getCol());
    }
}