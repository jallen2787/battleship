eximport java.util.*;

public class AttackTree {

    private class Node {
        Position position;
        boolean wasHit;
        Node left, right;

        Node(Position position, boolean wasHit) {
            this.position = position;
            this.wasHit = wasHit;
        }
    }

    private Node root;
    private int totalAttacks;
    private int totalHits;

    public AttackTree() {
        this.root = null;
        this.totalAttacks = 0;
        this.totalHits = 0;
    }

  
    public void insert(Position pos, boolean wasHit) {
        boolean inserted = insertRec(pos, wasHit);
        if (inserted) {
            totalAttacks++;
            if (wasHit) totalHits++;
        }
    }

  
    private boolean insertRec(Position pos, boolean wasHit) {
        if (root == null) {
            root = new Node(pos, wasHit);
            return true;
        }
        return insertNode(root, pos, wasHit);
    }

    private boolean insertNode(Node node, Position pos, boolean wasHit) {
        int comparison = comparePositions(pos, node.position);

        if (comparison == 0) {
            return false;     
        }
        else if (comparison < 0) {
            if (node.left == null) {
                node.left = new Node(pos, wasHit);
                return true;
            }
            return insertNode(node.left, pos, wasHit);
        } 
        else {
            if (node.right == null) {
                node.right = new Node(pos, wasHit);
                return true;
            }
            return insertNode(node.right, pos, wasHit);
        }
    }

    private int comparePositions(Position p1, Position p2) {
        if (p1.getRow() != p2.getRow())
            return p1.getRow() - p2.getRow();
        return p1.getCol() - p2.getCol();
    }

    public boolean contains(Position pos) {
        return searchRec(root, pos);
    }

    private boolean searchRec(Node node, Position pos) {
        if (node == null) return false;

        int comparison = comparePositions(pos, node.position);

        if (comparison == 0) return true;
        if (comparison < 0) return searchRec(node.left, pos);

        return searchRec(node.right, pos);
    }

    public void displayInOrder() {
        if (root == null) {
            System.out.println("  No attacks yet.");
            return;
        }
        displayInOrderRec(root);
    }

    private void displayInOrderRec(Node node) {
        if (node != null) {
            displayInOrderRec(node.left);
            System.out.println("  " + node.position +
                               " - " + (node.wasHit ? "HIT" : "MISS"));
            displayInOrderRec(node.right);
        }
    }

    public Map<String, Integer> getStats() {
        Map<String, Integer> stats = new HashMap<>();
        stats.put("total", totalAttacks);
        stats.put("hits", totalHits);
        stats.put("misses", totalAttacks - totalHits);
        return stats;
    }

    public int getHeight() {
        return getHeightRec(root);
    }

    private int getHeightRec(Node node) {
        if (node == null) return 0;
        return 1 + Math.max(getHeightRec(node.left), getHeightRec(node.right));
    }

    public List<Position> getAllAttacks() {
        List<Position> list = new ArrayList<>();
        inOrder(root, list);
        return list;
    }

    private void inOrder(Node node, List<Position> list) {
        if (node != null) {
            inOrder(node.left, list);
            list.add(node.position);
            inOrder(node.right, list);
        }
    }

    public int size() {
        return totalAttacks;
    }
}
