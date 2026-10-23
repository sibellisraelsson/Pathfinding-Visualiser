package src.Model;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a 2D grid graph used for pathfinding algorithms such as BFS.
 *
 * Each cell in the grid is represented by a {@link Node} and is connected
 * to its adjacent neighbors (up, down, left, right), forming an unweighted graph.
 *
 * The graph structure is stored internally as a 2D array where each node
 * can be accessed by its row and column index.
 *
 * AI was used as support for:
 * -grid logic guidance
 */
public class Graph {

    int rows;
    int cols;
    Node[][] grid;

    /**
     * Creates a grid graph and connects each node to its neighbors.
     *
     * @param cols number of columns (must be >= 0)
     * @param rows number of rows (must be >= 0)
     * @throws IllegalArgumentException if rows or cols are negative
     */
    public Graph(int cols, int rows) {
        if ((rows < 0 || cols < 0)) 
            throw new IllegalArgumentException("enter valid format");

        this.rows = rows;
        this.cols = cols;
        this.grid = new Node[rows][cols];

        //create nodes
        for (int col = 0; col < cols; col++) {
            for (int row = 0; row < rows; row++) {
                grid[row][col] = new Node(col, row);            
            }
        }

        //create neighbors
        for (int col = 0; col < cols; col++) {
            for (int row = 0; row < rows; row++) {
                //AI-generated code below
                Node current = grid[row][col];
                if (row > 0) current.addNeighbor(grid[row - 1][col]);     // up
                if (row < rows - 1) current.addNeighbor(grid[row + 1][col]); // down
                if (col > 0) current.addNeighbor(grid[row][col - 1]);     // left
                if (col < cols - 1) current.addNeighbor(grid[row][col + 1]); // right;

            }
        }
    }

    /**
     * Returns the node located at the specified grid position.
     *
     * @param row row index of the node
     * @param col column index of the node
     * @return the node at (row, col)
     */
    public Node getNode(int row, int col) {
        return grid[row][col];
    }
}
