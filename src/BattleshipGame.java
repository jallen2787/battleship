import java.util.*;


public class BattleshipGame {
    private Player player1;  
    private Player player2; 
    private Scanner scanner;
    private Queue<Player> turnQueue; 
    private GameStatistics stats;
    
    public BattleshipGame() {
        scanner = new Scanner(System.in);
        turnQueue = new LinkedList<>();
        stats = new GameStatistics();
    }
    
   
    public void start() {
        displayWelcome();
        setupPlayers();
        setupShips();
        playGame();
        endGame();
    }
    
    private void displayWelcome() {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║     WELCOME TO BATTLESHIP GAME!        ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println();
    }
    // Request users to enter names
    private void setupPlayers() {
        System.out.print("Enter Player 1 name: "); 
        String name1 = scanner.nextLine().trim();
        if (name1.isEmpty()) name1 = "Player 1";
        player1 = new Player(name1);
        
        System.out.print("Enter Player 2 name: ");
        String name2 = scanner.nextLine().trim();
        if (name2.isEmpty()) name2 = "Player 2";
        player2 = new Player(name2);
        

        turnQueue.offer(player1);
        turnQueue.offer(player2);
        
        System.out.println();
    }
    
    private void setupShips() {
        setupPlayerShips(player1);
        clearScreen();
        setupPlayerShips(player2);
        clearScreen();
    }
    
    private void setupPlayerShips(Player player) {
        System.out.println("=== " + player.getName() + "'s Ship Placement ===\n");
        
        for (Ship ship : player.getShips()) {
            boolean placed = false;
            while (!placed) {
                player.getBoard().display(false);
                System.out.println("\nPlacing: " + ship);
                System.out.println("Enter starting position (row col): ");
                
                try {
                    int row = scanner.nextInt();
                    int col = scanner.nextInt();
                    System.out.print("Horizontal? (y/n): ");
                    String orientation = scanner.next();
                    scanner.nextLine(); //Goes to a  newline
                    
                    boolean horizontal = orientation.toLowerCase().startsWith("y");
                    Position start = new Position(row, col);
                    
                    if (player.getBoard().placeShip(ship, start, horizontal)) {
                        System.out.println("✓ " + ship.getName() + " placed successfully!\n");
                        placed = true;
                    } else {
                        System.out.println("Invalid placement. Try again.\n");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input. Please enter numbers.\n");
                    scanner.nextLine(); 
                }
            }
        }
        
        System.out.println("All ships placed! Press Enter to continue...");
        scanner.nextLine();
    }
    
    private void playGame() {
        System.out.println("\n=== LET THE BATTLE BEGINS! ===\n");
        
        while (!isGameOver()) {
            Player currentPlayer = turnQueue.poll(); 
            Player opponent = (currentPlayer == player1) ? player2 : player1;
            
            takeTurn(currentPlayer, opponent);
            
            if (!isGameOver()) {
                turnQueue.offer(currentPlayer); 
            }
        }
    }
    
    private void takeTurn(Player attacker, Player defender) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println(attacker.getName() + "'s Turn");
        System.out.println("=".repeat(50));
        
        System.out.println("\nYour board:");
        attacker.getBoard().display(false);
        
        System.out.println("\nOpponent's board:");
        defender.getBoard().display(true);
        
        Position target = getAttackPosition(attacker, defender);
        
        int result = defender.getBoard().receiveAttack(target);
        
        boolean isHit = (result == 1 || result == 2);
        attacker.recordAttack(target, isHit);
        stats.recordAttack(attacker.getName(), isHit);
        
        displayAttackResult(result, defender.getBoard().getShipAt(target));
        
        System.out.println("\nPress Enter to continue...");
        scanner.nextLine();
        clearScreen();
    }
    
    private Position getAttackPosition(Player attacker, Player defender) {
        while (true) {
            System.out.print("\nEnter attack coordinates (row col) or 'stats' for statistics: ");
            String input = scanner.nextLine().trim();
            
            if (input.equalsIgnoreCase("stats")) {
                attacker.displayAttackHistory();
                Map<String, Integer> playerStats = attacker.getAttackStats();
                System.out.println("Total attacks: " + playerStats.get("total"));
                System.out.println("Hits: " + playerStats.get("hits"));
                System.out.println("Misses: " + playerStats.get("misses"));
                continue;
            }
            
            try {
                String[] parts = input.split("\\s+");
                int row = Integer.parseInt(parts[0]);
                int col = Integer.parseInt(parts[1]);
                
                Position pos = new Position(row, col);
                
                if (!defender.getBoard().isValidPosition(pos)) {
                    System.out.println("Invalid position. Must be 0-9.");
                    continue;
                }
                
                if (defender.getBoard().hasBeenAttacked(pos)) {
                    System.out.println(" Already attacked this position.");
                    continue;
                }
                
                return pos;
            } catch (Exception e) {
                System.out.println(" Invalid input. Enter row and column (0-9).");
            }
        }
    }
    
    private void displayAttackResult(int result, Ship ship) {
        System.out.println();
        switch (result) {
            case 0:
                System.out.println("💦 MISS!");
                break;
            case 1:
                System.out.println("🎯 HIT!");
                break;
            case 2:
                System.out.println("💥 HIT! You sunk the " + ship.getName() + "! 🚢🔱");
                break;
        }
    }
    
    private boolean isGameOver() {
        return player1.hasLost() || player2.hasLost();
    }
    
    private void endGame() {
        System.out.println("\n" + "=".repeat(20));
        System.out.println("GAME OVER!");
        System.out.println("=".repeat(20));
        
        Player winner = player1.hasLost() ? player2 : player1;
        System.out.println("\n🏆🥇 " + winner.getName() + " WINS! 🏆🥇\n");
        
        stats.displayStatistics();
        
        System.out.println("\nFinal Attack Histories:");
        player1.displayAttackHistory();
        System.out.println();
        player2.displayAttackHistory();
    }
    
    private void clearScreen() {

        for (int i = 0; i < 20; i++) {
            System.out.println();
        }
    }
    
    public Player getPlayer1() {
        return player1;
    }
    
    public Player getPlayer2() {
        return player2;
    }
    
    public static void main(String[] args) {
        BattleshipGame game = new BattleshipGame();
        game.start();
    }
}