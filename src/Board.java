import java.util.*;


public class Board {
    private static final int SIZE = 10;
    private char[][] grid;
    private HashMap<Position, Ship> shipPositions; 
    private Stack<Position> moveHistory;            
    private HashSet<Position> attacks;              
    private Random random;

    public Board() {
        grid = new char[SIZE][SIZE];
        shipPositions = new HashMap<>();
        moveHistory = new Stack<>();
        attacks = new HashSet<>();
        random = new Random();
        initializeGrid();
    }

    private void initializeGrid() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                grid[i][j] = '~';
            }
        }
    }

    public int getSize() {
        return SIZE;
    }

  
    public boolean placeShip(Ship ship, Position start, boolean horizontal) {
        List<Position> positions = new ArrayList<>();


        for (int i = 0; i < ship.getSize(); i++) {
            int row = horizontal ? start.getRow() : start.getRow() + i;
            int col = horizontal ? start.getCol() + i : start.getCol();

            Position pos = new Position(row, col);


            if (!isValidPosition(pos) || shipPositions.containsKey(pos)) {
                return false;
            }
            positions.add(pos);
        }


        for (Position pos : positions) {
            shipPositions.put(pos, ship);
            ship.addPosition(pos);
            grid[pos.getRow()][pos.getCol()] = 'S';
        }

        return true;
    }

 
    public boolean placeShipRandomly(String shipName, int size) {
        Ship ship = new Ship(shipName, size);  

        while (true) {
            int row = random.nextInt(SIZE);
            int col = random.nextInt(SIZE);
            boolean horizontal = random.nextBoolean();

            Position start = new Position(row, col);

            if (placeShip(ship, start, horizontal)) {
                return true;
            }
        }
    }


    public int receiveAttack(Position pos) {
        if (!isValidPosition(pos)) {
            return -1; 
        }

        if (attacks.contains(pos)) {
            return -1; 
        }

        attacks.add(pos);
        moveHistory.push(pos); 

        if (shipPositions.containsKey(pos)) {
            Ship ship = shipPositions.get(pos);
            ship.hit();
            grid[pos.getRow()][pos.getCol()] = 'X';

            if (ship.isSunk()) {
                return 2; 
            }
            return 1; 
        } else {
            grid[pos.getRow()][pos.getCol()] = 'O';
            return 0; 
        }
    }

  
    public Position undoLastAttack() {
        if (moveHistory.isEmpty()) {
            return null;
        }

        Position lastPos = moveHistory.pop();
        attacks.remove(lastPos);

        if (shipPositions.containsKey(lastPos)) {
            grid[lastPos.getRow()][lastPos.getCol()] = 'S';
        } else {
            grid[lastPos.getRow()][lastPos.getCol()] = '~';
        }

        return lastPos;
    }

    public boolean hasBeenAttacked(Position pos) {
        return attacks.contains(pos);
    }

    public boolean isValidPosition(Position pos) {
        return pos.getRow() >= 0 && pos.getRow() < SIZE &&
               pos.getCol() >= 0 && pos.getCol() < SIZE;
    }


    public boolean allShipsSunk() {
        Set<Ship> ships = new HashSet<>(shipPositions.values());
        for (Ship ship : ships) {
            if (!ship.isSunk()) {
                return false;
            }
        }
        return !ships.isEmpty();
    }


    public void display(boolean hideShips) {
        System.out.println("  0 1 2 3 4 5 6 7 8 9");
        for (int i = 0; i < SIZE; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < SIZE; j++) {
                char cell = grid[i][j];
                if (hideShips && cell == 'S') {
                    System.out.print("~ ");
                } else {
                    System.out.print(cell + " ");
                }
            }
            System.out.println();
        }
    }

    public char getCell(int row, int col) {
        return grid[row][col];
    }

    public Ship getShipAt(Position pos) {
        return shipPositions.get(pos);
    }

    public int getMoveHistorySize() {
        return moveHistory.size();
    }
}
