
package src.UI;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

/**
 * Header displayed above the pathfinding grid.
 *
 * Contains the application title, algorithm name,
 * and a subtle lavender accent line.
 */
public class HeaderPanel extends JPanel {

    private static final Color TITLE_COLOR = new Color(43, 37, 55);
    private static final Color SUBTITLE_COLOR = new Color(120, 113, 132);

    public HeaderPanel() {
        setOpaque(false);
        setLayout(new GridBagLayout());
        setPreferredSize(new Dimension(600, 82));

        JPanel textPanel = new JPanel();
        textPanel.setOpaque(false);
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Pathfinder Visualizer");
        title.setFont(new Font("SansSerif", Font.BOLD, 25));
        title.setForeground(TITLE_COLOR);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Breadth First Search Algorithm");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 14));
        subtitle.setForeground(SUBTITLE_COLOR);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        textPanel.add(title);
        textPanel.add(Box.createVerticalStrut(5));
        textPanel.add(subtitle);

        add(textPanel);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        int width = getWidth();
        int height = getHeight();

        RoundRectangle2D card = new RoundRectangle2D.Float(
            0, 0, width - 1, height - 1, 18, 18
        );

        // White card background
        g2.setColor(Color.WHITE);
        g2.fill(card);

        // Restrict accent line to rounded card boundaries
        Shape oldClip = g2.getClip();
        g2.clip(card);

        GradientPaint accent = new GradientPaint(
            0, height - 4,
            new Color(195, 172, 255),
            width, height - 4,
            new Color(172, 140, 245)
        );

        g2.setPaint(accent);
        g2.fillRect(0, height - 4, width, 4);

        g2.setClip(oldClip);

        // Subtle outer border
        g2.setColor(new Color(232, 226, 237));
        g2.setStroke(new BasicStroke(1f));
        g2.draw(card);

        g2.dispose();
    }
}
