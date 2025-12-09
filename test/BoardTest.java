import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;


public class BoardTest {
    private Board board;
    private Ship destroyer;
    private Ship cruiser;
    
    @BeforeEach
    public void setUp() {
        board = new Board();
        destroyer = new Ship("Destroyer", 2);
        cruiser = new Ship("Cruiser", 3);
    }
    
    @Test
    public void testBoardSize() {
        assertEquals(10, board.getSize());
    }
    
    @Test
    public void testPlaceShipHorizontally() {
        Position start = new Position(0, 0);
        assertTrue(board.placeShip(destroyer, start, true));
        
        assertEquals('S', board.getCell(0, 0));
        assertEquals('S', board.getCell(0, 1));
    }
    
    @Test
    public void testPlaceShipVertically() {
        Position start = new Position(2, 3);
        assertTrue(board.placeShip(cruiser, start, false));
        
        assertEquals('S', board.getCell(2, 3));
        assertEquals('S', board.getCell(3, 3));
        assertEquals('S', board.getCell(4, 3));
    }
    
    @Test
    public void testPlaceShipOutOfBounds() {
        Position start = new Position(0, 9);
        assertFalse(board.placeShip(destroyer, start, true));
    }
    
    @Test
    public void testPlaceShipOverlapping() {
        Position start1 = new Position(5, 5);
        Position start2 = new Position(5, 4);
        
        assertTrue(board.placeShip(destroyer, start1, true));
        assertFalse(board.placeShip(cruiser, start2, true));
    }
    
    @Test
    public void testReceiveAttackMiss() {
        Position pos = new Position(0, 0);
        int result = board.receiveAttack(pos);
        
        assertEquals(0, result);
        assertEquals('O', board.getCell(0, 0));
        assertTrue(board.hasBeenAttacked(pos));
    }
    
    @Test
    public void testReceiveAttackHit() {
        Position start = new Position(3, 3);
        board.placeShip(destroyer, start, true);
        
        Position attack = new Position(3, 3);
        int result = board.receiveAttack(attack);
        
        assertEquals(1, result);
        assertEquals('X', board.getCell(3, 3));
    }
    
    @Test
    public void testReceiveAttackSunk() {
        Position start = new Position(5, 5);
        board.placeShip(destroyer, start, true);
        
        board.receiveAttack(new Position(5, 5));
        int result = board.receiveAttack(new Position(5, 6));
        
        assertEquals(2, result); // Ship sunk
    }
    
    @Test
    public void testReceiveAttackAlreadyAttacked() {
        Position pos = new Position(1, 1);
        board.receiveAttack(pos);
        int result = board.receiveAttack(pos);
        
        assertEquals(-1, result); // Already attacked
    }
    
    @Test
    public void testReceiveAttackInvalidPosition() {
        Position pos = new Position(10, 10);
        int result = board.receiveAttack(pos);
        
        assertEquals(-1, result);
    }
    
    @Test
    public void testIsValidPosition() {
        assertTrue(board.isValidPosition(new Position(0, 0)));
        assertTrue(board.isValidPosition(new Position(9, 9)));
        assertFalse(board.isValidPosition(new Position(-1, 0)));
        assertFalse(board.isValidPosition(new Position(10, 5)));
    }
    
    @Test
    public void testAllShipsSunk() {
        Position start = new Position(0, 0);
        board.placeShip(destroyer, start, true);
        
        assertFalse(board.allShipsSunk());
        
        board.receiveAttack(new Position(0, 0));
        board.receiveAttack(new Position(0, 1));
        
        assertTrue(board.allShipsSunk());
    }
    
    @Test
    public void testUndoLastAttack() {
        Position pos = new Position(2, 2);
        board.receiveAttack(pos);
        
        assertEquals(1, board.getMoveHistorySize());
        
        Position undone = board.undoLastAttack();
        assertEquals(pos, undone);
        assertEquals(0, board.getMoveHistorySize());
    }
    
    @Test
    public void testUndoEmptyHistory() {
        assertNull(board.undoLastAttack());
    }
    
    @Test
    public void testGetShipAt() {
        Position start = new Position(4, 4);
        board.placeShip(cruiser, start, true);
        
        Ship ship = board.getShipAt(new Position(4, 5));
        assertEquals(cruiser, ship);
        
        assertNull(board.getShipAt(new Position(0, 0)));
    }
}