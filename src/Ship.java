import java.util.*;


public class Ship {
    private String name;
    private int size;
    private Queue<Position> positions; 
    private int hits;
    
    public Ship(String name, int size) {
        this.name = name;
        this.size = size;
        this.positions = new LinkedList<>();
        this.hits = 0;
    }
    
    public String getName() {
        return name;
    }
    
    public int getSize() {
        return size;
    }
    
    public void addPosition(Position pos) {
        positions.offer(pos);
    }
    
    public Queue<Position> getPositions() {
        return new LinkedList<>(positions);
    }
    
    public boolean occupiesPosition(Position pos) {
        return positions.contains(pos);
    }
    
    public void hit() {
        hits++;
    }
    
    public boolean isSunk() {
        return hits >= size;
    }
    
    public int getHits() {
        return hits;
    }
    
    @Override
    public String toString() {
        return name + " (" + size + " spaces)";
    }
}