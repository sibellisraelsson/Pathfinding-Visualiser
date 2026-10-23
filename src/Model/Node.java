package src.Model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a single node (cell) in a grid-based graph used for pathfinding.
 *
 * Each node stores its position (row and column) and maintains a list of
 * adjacent neighboring nodes used for traversal algorithms such as BFS.
 */
public class Node {

    int col;
    int row;
    List<Node> neighbors;

    /**
     * Creates a node at the specified grid position and initializes its neighbor list.
     *
     * @param x column coordinate of the node
     * @param y row coordinate of the node
     */
    public Node(int x, int y) {
        this.col = x;
        this.row = y;
        this.neighbors = new ArrayList<>();
    }

    /**
     * Get the column number of the node
     * @return the column of the node
     */
    public int getCol() {
        return this.col;
    }

    /**
     * Get the row number of the node
     * @return the row of the node
     */
    public int getRow() {
        return this.row;
    }

    /**
     * Get the adjacent nodes above, under and right and left of the node.
     * @return the neighboring nodes of the node.
     */
    public List<Node> getNeighbors() {
        return this.neighbors;
    }

    /**
     * Adds a node to the list of neighboring nodes.
     *
     * @param n the node to be added as a neighbor
     */
    public void addNeighbor(Node n) {
        this.neighbors.add(n);
    }

}
