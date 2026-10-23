package src.UI;

import javax.swing.*;
import java.awt.*;

/**
 * A toolbar panel displayed below the grid.
 * 
 * The panel contains:
 * - an instruction card with icons, title and information text
 * - a reset button
 * - a visualize button
 * 
 * AI was used as support for:
 * - layout and UI structure ideas using Swing panels and layouts
 * - styling suggestions for buttons, colors and spacing
 * - refactoring suggestions for improving readability and method structure
 * - minor documentation and comment improvements
 */
public class ToolBarPanel extends JPanel {

    private JLabel title;
    private JLabel infoText;
    private JLabel iconLabel;
    private JButton visualize;
    private JButton reset;


    /**
     * Creates the toolbar and adds the instruction panel and button panel.
     */
    public ToolBarPanel() {
        setupPanel();

        add(createInstructionPanel(), BorderLayout.CENTER);
        add(createButtonPanel(), BorderLayout.SOUTH);
    }

    /**
     * Sets the layout and size of the toolbar.
     */
    private void setupPanel() {
        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(600, 120));
        setOpaque(false);
    }

    /**
     * Creates the instruction card shown above the buttons.
     *
     * @return a panel containing the instruction icon and text
     */
    private JPanel createInstructionPanel() {

        title = new JLabel("Choose a start cell!");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(new Color(45, 40, 55));

        infoText = new JLabel("Click on a cell to choose a starting point.");
        infoText.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        infoText.setForeground(new Color(120, 110, 130));

        // Creates the default mouse icon shown during start and goal selection.
        iconLabel = new JLabel(loadIcon("src/assets/mouseBlack.png", 32, 32));

        // Panel that contains only text.
        JPanel instructionText = new JPanel();
        instructionText.setLayout(new BoxLayout(instructionText, BoxLayout.Y_AXIS));
        instructionText.setOpaque(false);

        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        infoText.setAlignmentX(Component.LEFT_ALIGNMENT);

        instructionText.add(title);
        instructionText.add(Box.createVerticalStrut(4));
        instructionText.add(infoText);


        // Panel that contains an icon next to the text. 
        JPanel instructionContent = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 12, 0)
        );

        instructionContent.setOpaque(false);

        instructionContent.add(iconLabel);
        instructionContent.add(instructionText);


        // Creates the instruction card.
        JPanel instructionCard = new RoundedPanel(new BorderLayout());

        instructionCard.setBackground(new Color(250, 245, 255));

        instructionCard.setBorder(
            BorderFactory.createEmptyBorder(12, 12, 12, 12)
        );

        instructionCard.add(instructionContent, BorderLayout.CENTER);

        return instructionCard;
    }

    /**
     * Uses an image from the given file and scales it to the given size.
     *
     * @param path the path to the image file
     * @param width the width the icon should be scaled to
     * @param height the height the icon should be scaled to
     * @return a scaled ImageIcon
     */
    private ImageIcon loadIcon(String path, int width, int height) {
        ImageIcon originalIcon = new ImageIcon(path);

        Image scaledImage = originalIcon.getImage().getScaledInstance(
            width,
            height,
            Image.SCALE_SMOOTH
        );

        return new ImageIcon(scaledImage);
    }

    /**
     * Creates the lower button panel, below the instructionPanel, containing the reset and visualize buttons.
     *
     * @return a panel containing the toolbar buttons
     */
    private JPanel createButtonPanel() {
        reset = createResetButton();
        visualize = createVisualizeButton();

        JPanel buttons = new JPanel(new BorderLayout());
        buttons.setOpaque(false);
        buttons.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));

        buttons.add(reset, BorderLayout.WEST);
        buttons.add(visualize, BorderLayout.EAST);

        return buttons;
    }

    /**
     * Creates the reset button.
     *
     * @return the reset button
     */
    private JButton createResetButton() {
        JButton button = new JButton("⟳ Reset");

        button.setFocusPainted(false);
        button.setBackground(Color.WHITE);
        button.setForeground(new Color(40, 40, 40));
        button.setFont(new Font("SansSerif", Font.BOLD, 12));

        button.setOpaque(true);
        button.setContentAreaFilled(true);

        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(170, 170, 170), 1),
                BorderFactory.createEmptyBorder(5, 12, 5, 12)
        ));

        return button;
    }

    /**
     * Creates the visualize button.
     * 
     * The button is initially disabled and becomes enabled only after
     * both a start cell and a goal cell have been selected.
     * 
     * Different colors and borders are used to visually indicate
     * whether the button is active or inactive.
     *
     * @return the visualize button
     */
    private JButton createVisualizeButton() {
        JButton button = new JButton("▷  Visualize");

        button.setFont(new Font("SansSerif", Font.BOLD, 12));
        button.setBackground(new Color(65, 95, 170));
        button.setForeground(new Color(250, 250, 255));

        button.setDisabledIcon(null);
        button.setDisabledSelectedIcon(null);

        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setContentAreaFilled(true);

        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(95, 120, 190), 1, true),
                BorderFactory.createEmptyBorder(7, 18, 7, 18)
        ));

        button.setPreferredSize(new Dimension(135, 34));

        button.setEnabled(false);
        button.setBackground(new Color(220, 225, 235));
        button.setForeground(new Color(140, 145, 155)); // Makes the visulize button doesn't work until a start and goal cell have been chosen.

        button.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(new Color(190, 195, 205), 1, true),
        BorderFactory.createEmptyBorder(7, 18, 7, 18)
        ));

        return button;
    }

    /**
     * Changes the instruction text and icon when the user is ready to pick the start cell.
     */
    public void startText() {
        title.setText("Choose a start cell!");
        infoText.setText("Click on a cell to choose a starting point.");
        iconLabel.setIcon(loadIcon("src/assets/mouseBlack.png", 32, 32));
        
        visualize.setEnabled(false);
        visualize.setBackground(new Color(220, 225, 235));
        visualize.setForeground(new Color(140, 145, 155));

        visualize.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(190, 195, 205), 1, true),
                BorderFactory.createEmptyBorder(7, 18, 7, 18)
        ));
    }

    /**
     * Changes the instruction text and icon when the user is ready to pick the goal cell.
     */
    public void goalText() {
        title.setText("Choose a goal cell!");
        infoText.setText("Click on a cell to set it as the goal.");
        iconLabel.setIcon(loadIcon("src/assets/mouseBlack.png", 32, 32));
    }

    /**
     * Updates the instruction text and icon when the grid is ready to be visualized.
     */
    public void visualizeText() {
        title.setText("Visualize!");
        infoText.setText("Click on the Visualize button.");
        iconLabel.setIcon(loadIcon("src/assets/visulize.png", 60, 60));
        
        visualize.setEnabled(true);
        visualize.setBackground(new Color(65, 95, 170));
        visualize.setForeground(new Color(250, 250, 255));

        visualize.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(new Color(95, 120, 190), 1, true),
        BorderFactory.createEmptyBorder(7, 18, 7, 18)
        ));
    }

    /**
     * Gets the visualize button so other classes can add an ActionListener.
     *
     * @return the visualize button
     */
    public JButton getVisualizeButton() {
        return visualize;
    }

    /**
     * Gets the reset button so other classes can add an ActionListener.
     *
     * @return the reset button
     */
    public JButton getResetButton() {
        return reset;
    }

    /**
     * Enables or disables the reset button.
     *
     * Used to prevent resetting the grid while
     * the BFS visualization is running.
     *
     * @param enabled true to enable the reset button,
     *                false to disable it
     */
    public void setEnabledResetButton(boolean enabled) {
        reset.setEnabled(enabled);
    }
}