import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;


public class PlayerTest {
    private Player player;
    
    @BeforeEach
    public void setUp() {
        player = new Player("TestPlayer");
    }
    
    @Test
    public void testPlayerCreation() {
        assertEquals("TestPlayer", player.getName());
        assertNotNull(player.getBoard());
        assertNotNull(player.getShips());
    }
    
    @Test
    public void testInitialShips() {
        List<Ship> ships = player.getShips();
        
        assertEquals(5, ships.size());
        
       
        assertEquals("Carrier", ships.get(0).getName());
        assertEquals(5, ships.get(0).getSize());
        
        assertEquals("Battleship", ships.get(1).getName());
        assertEquals(4, ships.get(1).getSize());
        
        assertEquals("Destroyer", ships.get(4).getName());
        assertEquals(2, ships.get(4).getSize());
    }
    
    @Test
    public void testAllShipsPlacedInitially() {
        assertFalse(player.allShipsPlaced());
    }
    
    @Test
    public void testAllShipsPlacedAfterPlacement() {
       
        player.getBoard().placeShip(player.getShips().get(0), new Position(0, 0), true);
        player.getBoard().placeShip(player.getShips().get(1), new Position(1, 0), true);
        player.getBoard().placeShip(player.getShips().get(2), new Position(2, 0), true);
        player.getBoard().placeShip(player.getShips().get(3), new Position(3, 0), true);
        player.getBoard().placeShip(player.getShips().get(4), new Position(4, 0), true);
        
        assertTrue(player.allShipsPlaced());
    }
    
    @Test
    public void testRecordAttack() {
        Position pos = new Position(5, 5);
        player.recordAttack(pos, true);
        
        Map<String, Integer> stats = player.getAttackStats();
        assertEquals(1, stats.get("total"));
        assertEquals(1, stats.get("hits"));
    }
    
    @Test
    public void testMultipleAttacks() {
        player.recordAttack(new Position(1, 1), true);
        player.recordAttack(new Position(2, 2), false);
        player.recordAttack(new Position(3, 3), true);
        
        Map<String, Integer> stats = player.getAttackStats();
        assertEquals(3, stats.get("total"));
        assertEquals(2, stats.get("hits"));
        assertEquals(1, stats.get("misses"));
    }
    
    @Test
    public void testHasNotLostInitially() {
        assertFalse(player.hasLost());
    }
    
    @Test
    public void testHasLostAfterAllShipsSunk() {
       
        Ship destroyer = player.getShips().get(4);
        player.getBoard().placeShip(destroyer, new Position(0, 0), true);
        
        
        player.getBoard().receiveAttack(new Position(0, 0));
        player.getBoard().receiveAttack(new Position(0, 1));
        
        assertTrue(player.hasLost());
    }
    
    @Test
    public void testGetAttackStatsEmpty() {
        Map<String, Integer> stats = player.getAttackStats();
        
        assertEquals(0, stats.get("total"));
        assertEquals(0, stats.get("hits"));
        assertEquals(0, stats.get("misses"));
    }
}