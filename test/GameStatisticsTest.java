import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;


public class GameStatisticsTest {
    private GameStatistics stats;
    
    @BeforeEach
    public void setUp() {
        stats = new GameStatistics();
    }
    
    @Test
    public void testRecordAttackHit() {
        stats.recordAttack("Player1", true);
        
        Map<String, Integer> playerStats = stats.getPlayerHits("Player1");
        assertEquals(1, playerStats.get("hits"));
        assertEquals(1, playerStats.get("total"));
    }
    
    @Test
    public void testRecordAttackMiss() {
        stats.recordAttack("Player1", false);
        
        Map<String, Integer> playerStats = stats.getPlayerHits("Player1");
        assertEquals(0, playerStats.get("hits"));
        assertEquals(1, playerStats.get("total"));
    }
    
    @Test
    public void testMultipleAttacks() {
        stats.recordAttack("Player1", true);
        stats.recordAttack("Player1", true);
        stats.recordAttack("Player1", false);
        stats.recordAttack("Player1", true);
        
        Map<String, Integer> playerStats = stats.getPlayerHits("Player1");
        assertEquals(3, playerStats.get("hits"));
        assertEquals(4, playerStats.get("total"));
    }
    
    @Test
    public void testMultiplePlayers() {
        stats.recordAttack("Player1", true);
        stats.recordAttack("Player1", false);
        stats.recordAttack("Player2", true);
        stats.recordAttack("Player2", true);
        
        Map<String, Integer> player1Stats = stats.getPlayerHits("Player1");
        Map<String, Integer> player2Stats = stats.getPlayerHits("Player2");
        
        assertEquals(1, player1Stats.get("hits"));
        assertEquals(2, player1Stats.get("total"));
        
        assertEquals(2, player2Stats.get("hits"));
        assertEquals(2, player2Stats.get("total"));
    }
    
    @Test
    public void testGetPlayerHitsNonExistent() {
        assertNull(stats.getPlayerHits("NonExistent"));
    }
    
    @Test
    public void testAccuracyCalculation() {
        // Player1: 3/4 = 75%
        stats.recordAttack("Player1", true);
        stats.recordAttack("Player1", true);
        stats.recordAttack("Player1", true);
        stats.recordAttack("Player1", false);
        
   
        stats.recordAttack("Player2", true);
        stats.recordAttack("Player2", false);
        
        Map<String, Integer> player1Stats = stats.getPlayerHits("Player1");
        Map<String, Integer> player2Stats = stats.getPlayerHits("Player2");
        
        double accuracy1 = (player1Stats.get("hits") * 100.0) / player1Stats.get("total");
        double accuracy2 = (player2Stats.get("hits") * 100.0) / player2Stats.get("total");
        
        assertEquals(75.0, accuracy1, 0.01);
        assertEquals(50.0, accuracy2, 0.01);
    }
    
    @Test
    public void testMergeSortByHits() {
        stats.recordAttack("Karen", true);
        stats.recordAttack("Karen", true);
        stats.recordAttack("Karen", true);
        
        stats.recordAttack("James", true);
        stats.recordAttack("James", true);
        
        stats.recordAttack("Daniel", true);
        stats.recordAttack("Daniel", true);
        stats.recordAttack("Daniel", true);
        stats.recordAttack("Daniel", true);
        
        List<?> sorted = stats.mergeSortByHits();
        
        
        assertEquals(3, sorted.size());
    }
    
    @Test
    public void testZeroAttacks() {
        Map<String, Integer> playerStats = stats.getPlayerHits("EmptyPlayer");
        assertNull(playerStats);
    }
    
    @Test
    public void testPerfectAccuracy() {
        stats.recordAttack("Perfect", true);
        stats.recordAttack("Perfect", true);
        stats.recordAttack("Perfect", true);
        
        Map<String, Integer> playerStats = stats.getPlayerHits("Perfect");
        assertEquals(3, playerStats.get("hits"));
        assertEquals(3, playerStats.get("total"));
        
        double accuracy = (playerStats.get("hits") * 100.0) / playerStats.get("total");
        assertEquals(100.0, accuracy, 0.01);
    }
    
    @Test
    public void testZeroAccuracy() {
        stats.recordAttack("Unlucky", false);
        stats.recordAttack("Unlucky", false);
        stats.recordAttack("Unlucky", false);
        
        Map<String, Integer> playerStats = stats.getPlayerHits("Unlucky");
        assertEquals(0, playerStats.get("hits"));
        assertEquals(3, playerStats.get("total"));
        
        double accuracy = (playerStats.get("hits") * 100.0) / playerStats.get("total");
        assertEquals(0.0, accuracy, 0.01);
    }
}