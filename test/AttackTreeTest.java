import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;


public class AttackTreeTest {
    private AttackTree tree;
    
    @BeforeEach
    public void setUp() {
        tree = new AttackTree();
    }
    
    @Test
    public void testInsertSingleNode() {
        Position pos = new Position(5, 5);
        tree.insert(pos, true);
        
        assertTrue(tree.contains(pos));
        assertEquals(1, tree.size());
    }
    
    @Test
    public void testInsertMultipleNodes() {
        tree.insert(new Position(5, 5), true);
        tree.insert(new Position(3, 3), false);
        tree.insert(new Position(7, 7), true);
        
        assertEquals(3, tree.size());
    }
    
    @Test
    public void testContains() {
        Position pos1 = new Position(2, 2);
        Position pos2 = new Position(8, 8);
        Position pos3 = new Position(4, 4);
        
        tree.insert(pos1, true);
        tree.insert(pos2, false);
        
        assertTrue(tree.contains(pos1));
        assertTrue(tree.contains(pos2));
        assertFalse(tree.contains(pos3));
    }
    
    @Test
    public void testGetStatsEmpty() {
        Map<String, Integer> stats = tree.getStats();
        
        assertEquals(0, stats.get("total"));
        assertEquals(0, stats.get("hits"));
        assertEquals(0, stats.get("misses"));
    }
    
    @Test
    public void testGetStatsWithData() {
        tree.insert(new Position(1, 1), true);
        tree.insert(new Position(2, 2), true);
        tree.insert(new Position(3, 3), false);
        tree.insert(new Position(4, 4), true);
        
        Map<String, Integer> stats = tree.getStats();
        
        assertEquals(4, stats.get("total"));
        assertEquals(3, stats.get("hits"));
        assertEquals(1, stats.get("misses"));
    }
    
    @Test
    public void testGetHeight() {
        assertEquals(0, tree.getHeight());
        
        tree.insert(new Position(5, 5), true);
        assertEquals(1, tree.getHeight());
        
        tree.insert(new Position(3, 3), true);
        tree.insert(new Position(7, 7), true);
        assertEquals(2, tree.getHeight());
    }
    
    @Test
    public void testGetAllAttacksSorted() {
        tree.insert(new Position(5, 5), true);
        tree.insert(new Position(2, 2), false);
        tree.insert(new Position(8, 8), true);
        tree.insert(new Position(1, 1), false);
        
        List<Position> attacks = tree.getAllAttacks();
        
        assertEquals(4, attacks.size());
        
        // Check sorted order (by row, then col)
        assertEquals(new Position(1, 1), attacks.get(0));
        assertEquals(new Position(2, 2), attacks.get(1));
        assertEquals(new Position(5, 5), attacks.get(2));
        assertEquals(new Position(8, 8), attacks.get(3));
    }
    
    @Test
    public void testInsertDuplicate() {
        Position pos = new Position(3, 3);
        tree.insert(pos, true);
        tree.insert(pos, false);
        
        // Should not insert duplicate
        assertEquals(1, tree.size());
    }
    
    @Test
    public void testSortingByColumn() {
        tree.insert(new Position(1, 5), true);
        tree.insert(new Position(1, 2), false);
        tree.insert(new Position(1, 8), true);
        
        List<Position> attacks = tree.getAllAttacks();
        
        assertEquals(new Position(1, 2), attacks.get(0));
        assertEquals(new Position(1, 5), attacks.get(1));
        assertEquals(new Position(1, 8), attacks.get(2));
    }
    
    @Test
    public void testComplexInsertion() {
        // Insert in random order
        tree.insert(new Position(4, 7), true);
        tree.insert(new Position(2, 3), false);
        tree.insert(new Position(6, 1), true);
        tree.insert(new Position(1, 9), false);
        tree.insert(new Position(8, 5), true);
        
        assertEquals(5, tree.size());
        
        List<Position> attacks = tree.getAllAttacks();
        

        for (int i = 0; i < attacks.size() - 1; i++) {
            Position current = attacks.get(i);
            Position next = attacks.get(i + 1);
            
            assertTrue(current.getRow() < next.getRow() || 
                      (current.getRow() == next.getRow() && 
                       current.getCol() < next.getCol()));
        }
    }
}