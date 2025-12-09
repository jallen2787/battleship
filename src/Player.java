import java.util.*;


public class Player {
    private String name;
    private Board board;
    private List<Ship> ships;
    private AttackTree attackTree; 
    
    public Player(String name) {
        this.name = name;
        this.board = new Board();
        this.ships = new ArrayList<>();
        this.attackTree = new AttackTree();
        initializeShips();
    }
    
    private void initializeShips() {
        ships.add(new Ship("Carrier", 5));
        ships.add(new Ship("Battleship", 4));
        ships.add(new Ship("Cruiser", 3));
        ships.add(new Ship("Submarine", 3));
        ships.add(new Ship("Destroyer", 2));
    }
    
    public String getName() {
        return name;
    }
    
    public Board getBoard() {
        return board;
    }
    
    public List<Ship> getShips() {
        return ships;
    }
    

    public void recordAttack(Position pos, boolean hit) {
        attackTree.insert(pos, hit);
    }
    

    public Map<String, Integer> getAttackStats() {
        return attackTree.getStats();
    }
    

    public void displayAttackHistory() {
        System.out.println(name + "'s Attack History (sorted by position):");
        attackTree.displayInOrder();
    }
    
    public boolean allShipsPlaced() {
        for (Ship ship : ships) {
            if (ship.getPositions().isEmpty()) {
                return false;
            }
        }
        return true;
    }
    
    public boolean hasLost() {
        return board.allShipsSunk();
    }
}