
package src.UI;

import javax.swing.*;
import java.awt.*;

/**
 * Main entry point for the pathfinding visualizer application.
 *
 * Creates the main window and connects the header,
 * grid, and toolbar.
 */
public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Pathfinder Visualizer");

            HeaderPanel headerPanel = new HeaderPanel();
            Grid grid = new Grid();
            ToolBarPanel toolBarPanel = new ToolBarPanel();

            // Starts the BFS visualization
            toolBarPanel.getVisualizeButton().addActionListener(e -> {
                grid.startVisualization();
            });

            // Resets the grid
            toolBarPanel.getResetButton().addActionListener(e -> {
                grid.resetGrid();
            });

            // Connects the toolbar to the grid
            grid.setToolBarPanel(toolBarPanel);

            // Main application container
            JPanel mainPanel = new JPanel(new BorderLayout(0, 16));

            mainPanel.setBorder(
                BorderFactory.createEmptyBorder(24, 24, 24, 24)
            );

            mainPanel.setBackground(new Color(250, 247, 244));

            // Header above the grid
            mainPanel.add(headerPanel, BorderLayout.NORTH);

            // Existing grid in the center
            mainPanel.add(grid, BorderLayout.CENTER);

            // Existing toolbar below the grid
            mainPanel.add(toolBarPanel, BorderLayout.SOUTH);

            frame.setContentPane(mainPanel);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setResizable(false);
            frame.setVisible(true);
        });
    }
}
