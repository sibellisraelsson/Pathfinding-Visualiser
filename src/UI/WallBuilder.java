package src.UI;

/**
 * Responsible for generating predefined wall layouts for the grid.
 *
 * This class applies a default wall configuration to create
 * obstacles for the BFS visualization. The wall placement is
 * designed to make the pathfinding more visually interesting
 * while still allowing valid paths across the grid.
 *
 * AI was used as minor support for suggesting some wall placement ideas.
 * The implementation and integration into the program were done manually.
 */
public class WallBuilder {
    
    /**
     * Applies a predefined set of walls to the grid.
     *
     * The method creates a mixture of:
     * - horizontal walls
     * - vertical walls
     * - individual blocked cells
     *
     * This creates a maze-like structure for testing and
     * visualizing the BFS algorithm.
     *
     * @param grid the grid whose cells will be updated with walls
     */
    public void applyDefaultWalls(Grid.State[][] grid) {
      
        // Upper section
        addHorizontalWall(2, 3, 5, grid);
        addHorizontalWall(2, 9, 11, grid);

        grid[3][14] = Grid.State.WALL;
        grid[4][6] = Grid.State.WALL;

        addVerticalWall(4, 5, 7, grid);
        grid[6][10] = Grid.State.WALL;

        // Upper middle section
        addHorizontalWall(8, 2, 4, grid);
        addVerticalWall(7, 7, 9, grid);

        grid[7][12] = Grid.State.WALL;
        grid[9][14] = Grid.State.WALL;
        grid[10][5] = Grid.State.WALL;

        // Middle section
        addHorizontalWall(10, 9, 11, grid);
        addVerticalWall(12, 9, 11, grid);

        grid[11][15] = Grid.State.WALL;
        grid[12][3] = Grid.State.WALL;
        grid[12][17] = Grid.State.WALL;

        addHorizontalWall(13, 6, 7, grid);

        // Lower middle section
        addVerticalWall(8, 14, 16, grid);
        addHorizontalWall(15, 3, 5, grid);
        addHorizontalWall(15, 11, 13, grid);

        grid[14][15] = Grid.State.WALL;
        grid[16][6] = Grid.State.WALL;
        grid[16][14] = Grid.State.WALL;

        // Lower section
        addHorizontalWall(18, 8, 10, grid);

        grid[17][2] = Grid.State.WALL;
        grid[18][15] = Grid.State.WALL;
        grid[19][5] = Grid.State.WALL;

        // Upper right section
        addHorizontalWall(3, 15, 17, grid);
        grid[5][18] = Grid.State.WALL;
        grid[6][16] = Grid.State.WALL;

        // Right middle section
        addVerticalWall(17, 9, 11, grid);
        grid[12][18] = Grid.State.WALL;
        grid[14][16] = Grid.State.WALL;

        // Lower right section
        addHorizontalWall(17, 15, 17, grid);
        grid[18][19] = Grid.State.WALL;
        grid[19][16] = Grid.State.WALL;

        // Upper left corner
        grid[1][2] = Grid.State.WALL;
        addVerticalWall(2, 4, 5, grid);

        // Lower left corner
        addHorizontalWall(18, 2, 3, grid);
        grid[16][1] = Grid.State.WALL;
    }


    /**
     * Creates a horizontal wall between two columns
     * on a specified row.
     *
     * @param row the row where the wall is placed
     * @param startCol starting column index
     * @param endCol ending column index
     * @param grid grid to modify
     */
    private void addHorizontalWall(int row, int startCol, int endCol, Grid.State[][] grid) {
        for (int i = startCol; i <= endCol; i++) {
            grid[row][i] = Grid.State.WALL;
        }
    }
    
    /**
     * Creates a vertical wall between two rows
     * on a specified column.
     *
     * @param col the column where the wall is placed
     * @param startRow starting row index
     * @param endRow ending row index
     * @param grid grid to modify
     */
    private void addVerticalWall(int col, int startRow, int endRow, Grid.State[][] grid) {
        for (int i = startRow; i <= endRow; i++) {
            grid[i][col] = Grid.State.WALL;
        }
    }
}
