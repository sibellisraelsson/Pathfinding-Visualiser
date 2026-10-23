package src.UI;
import src.Controller.BFSController;
import src.Model.Graph;
import src.Model.Node;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * A grid panel used to visualize pathfinding using Breadth First Search (BFS).
 *
 * The grid allows the user to:
 * - select a start node
 * - select a goal node
 * - visualize the BFS algorithm
 * - reset the visualization
 *
 * The grid contains predefined walls and updates visually as nodes
 * are visited and the final shortest path is found.
 *
 * AI was used as minor support for:
 * - documentation suggestions and comment improvements
 * - discussing Swing layout structure and event handling
 * - small refactoring suggestions for readability
 *
 * Core implementation, logic and program structure were implemented manually.
 */
public class Grid extends JPanel {
    
    private int rows;
    private int cols;
    private int cellSize;
    private State[][] grid;
    private Mode currentMode;
    private ToolBarPanel toolBarPanel;

    private int startRow;
    private int startCol;
    private int goalRow;
    private int goalCol;

    /**
     * Represents the visual state of a cell.
     */
    public enum State {
        EMPTY,
        START, 
        GOAL,
        WALL,
        VISITED,
        PATH
    }

    /**
     * Represents the current interaction mode.
     */
    private enum Mode {
        START_MODE,
        GOAL_MODE,
        DONE
    }

    /**
     * Creates the grid panel and initializes:
     * - grid size
     * - default cell states
     * - wall layout
     * - mouse interaction for selecting nodes
     */
    public Grid() {
        rows = 20;
        cols = 20;
        cellSize = 30;

        setBackground(Color.WHITE);

        grid = new State[rows][cols];

        // Initialize all cells as EMPTY
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                grid[row][col] = State.EMPTY;
            }
        }

        // Adds predefined walls
        WallBuilder builder = new WallBuilder();
        builder.applyDefaultWalls(grid);

        // User starts by selecting a start node
        currentMode = Mode.START_MODE;

        addMouseListener(
            new MouseAdapter() {
                
                /**
                 * Handles mouse clicks on the grid.
                 *
                 * The user first selects a start node and then a goal node.
                 * Invalid selections such as walls or overlapping nodes are prevented.
                 *
                 * @param e mouse event containing click coordinates
                 */
                @Override
                public void mousePressed(MouseEvent e) {
                    
                    int x = e.getX();
                    int y = e.getY();

                    int col = x / cellSize;
                    int row = y / cellSize;

                    // Prevent invalid coordinates
                    if (row < 0 || row >= rows || col < 0 || col >= cols) {
                        return;
                    }

                    // Prevent selecting walls
                    if (grid[row][col] == State.WALL) {
                        return;
                    }

                    // Prevent same cell being start and goal
                    if (currentMode == Mode.START_MODE && grid[row][col] == State.GOAL) {
                        return;
                    }

                    if (currentMode == Mode.GOAL_MODE && grid[row][col] == State.START) {
                        return;
                    }
                    
                    // Handle the node selection depending on the mode.
                    if (currentMode == Mode.START_MODE) {
                        grid[row][col] = State.START;

                        startRow = row;
                        startCol = col;

                        currentMode = Mode.GOAL_MODE;

                        if (toolBarPanel != null) {
                            toolBarPanel.goalText();
                        }
    
                    } else if (currentMode == Mode.GOAL_MODE) {
                        grid[row][col] = State.GOAL;

                        goalRow = row;
                        goalCol = col;

                        currentMode = Mode.DONE;

                        if (toolBarPanel != null) {
                            toolBarPanel.visualizeText();
                        }
                    }

                    repaint();
                }
            }
        );
        
    }

    /**
     * Draws the grid and renders cells depending on their state.
     *
     * Different colors are used for:
     * - start node
     * - goal node
     * - walls
     * - visited nodes
     * - shortest path
     *
     * @param g graphics object used for rendering
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {

                int x = col * cellSize;
                int y = row * cellSize;

                State currentState = grid[row][col];
                
                if (currentState == State.EMPTY) {
                    g.setColor(Color.WHITE);
                    g.fillRect(x, y, cellSize, cellSize);

                } else if (currentState == State.START) {
                    g.setColor(Color.GREEN);
                    g.fillRect(x, y, cellSize, cellSize);

                } else if (currentState == State.GOAL) {
                    g.setColor(Color.RED);
                    g.fillRect(x, y, cellSize, cellSize);

                } else if (currentState == State.WALL) {
                    g.setColor(new Color(38, 38, 38));
                    g.fillRect(x, y, cellSize, cellSize);

                } else if (currentState == State.VISITED) {
                    g.setColor(new Color(190, 210, 240));
                    g.fillRect(x, y, cellSize, cellSize);

                } else if (currentState == State.PATH) {
                    g.setColor(new Color(245, 200, 120));
                    g.fillRect(x, y, cellSize, cellSize);
                }

                g.setColor(new Color(225, 220, 215));                
                g.drawRect(x, y, cellSize, cellSize);
            }
        }
    }

    /**
     * Returns the preferred size of the grid.
     *
     * Used together with pack() in the main frame.
     *
     * @return preferred grid dimension
     */    
    @Override
    public Dimension getPreferredSize() {
        return new Dimension(cols * cellSize, rows * cellSize);
    }

    /**
     * Connects the toolbar panel to the grid.
     *
     * @param toolBarPanel toolbar reference
     */
    public void setToolBarPanel(ToolBarPanel toolBarPanel) {
        this.toolBarPanel = toolBarPanel;
    }

    /**
     * Highlights a visited node during BFS visualization.
     *
     * @param node node to highlight
     */
    public void highlight(Node node) {
        int row = node.getRow();
        int col = node.getCol();

        if (grid[row][col] == State.EMPTY) {
            grid[row][col] = State.VISITED;
        }

        repaint();
    }

    /**
     * Displays the final shortest path.
     *
     * @param node node belonging to the shortest path
     */
    public void showPath(Node node) {
        int row = node.getRow();
        int col = node.getCol();

        if (grid[row][col] == State.EMPTY || grid[row][col] == State.VISITED) {
            grid[row][col] = State.PATH;
        }

            repaint();
    }

    /**
     * Checks whether a specific cell is a wall.
     *
     * @param row row index
     * @param col column index
     * @return true if the cell is a wall
     */
    public boolean isWall(int row, int col) {
        return grid[row][col] == State.WALL;
    }
    
    /**
     * Starts the BFS visualization process.
     * 
     * Creates the graph representation and passes
     * start and goal nodes to the controller.
     *
     * Disables the reset button while the visualization is running,
     * creates a graph representation of the grid, retrieves the
     * selected start and goal nodes, and starts the BFS controller.
     */
    public void startVisualization() {
        if (toolBarPanel != null) {
            toolBarPanel.setEnabledResetButton(false);
        }
        
        Graph graph = new Graph(cols, rows);

        Node start = graph.getNode(startRow, startCol);
        Node goal = graph.getNode(goalRow, goalCol);

        BFSController controller = new BFSController(this);
        controller.startBFS(start, goal);

    }

    /**
     * Called when the BFS visualization has finished.
     *
     * Re-enables the reset button after the animation
     * and path visualization are complete.
     */
    public void onVisualization() {
        if (toolBarPanel != null) {
            toolBarPanel.setEnabledResetButton(true);
        }
    }

    /**
     * Resets the grid to its initial state.
     *
     * Clears all non-wall cells, removes start and goal nodes,
     * restores the selection mode to choosing a start node,
     * updates the toolbar text, and repaints the grid.
     */
    public void resetGrid() {
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {

                if (grid[row][col] != State.WALL) {
                    grid[row][col] = State.EMPTY;
                }
            }
        }

        currentMode = Mode.START_MODE;

        if (toolBarPanel != null) {
            toolBarPanel.startText();
        }

        repaint();
    }
}

