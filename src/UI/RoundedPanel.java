
package src.UI;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class RoundedPanel extends JPanel {

    public RoundedPanel(LayoutManager layout) {
        super(layout);
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        int w = getWidth();
        int h = getHeight();

        RoundRectangle2D card = new RoundRectangle2D.Float(
            0, 0, w - 1, h - 1, 18, 18
        );

        // Light lavender background
        g2.setColor(new Color(250, 245, 255));
        g2.fill(card);

        // Lavender accent line
        Shape oldClip = g2.getClip();
        g2.clip(card);

        g2.setPaint(new GradientPaint(
            0, h - 4,
            new Color(195, 172, 255),
            w, h - 4,
            new Color(172, 140, 245)
        ));

        g2.fillRect(0, h - 4, w, 4);
        g2.setClip(oldClip);

        // Rounded border
        g2.setColor(new Color(215, 200, 240));
        g2.setStroke(new BasicStroke(1f));
        g2.draw(card);

        g2.dispose();
    }
}