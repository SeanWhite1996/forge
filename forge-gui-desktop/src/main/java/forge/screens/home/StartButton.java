package forge.screens.home;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.SwingUtilities;

import forge.toolbox.FSkin;
import forge.toolbox.FSkin.SkinnedButton;

@SuppressWarnings("serial")
public class StartButton extends SkinnedButton {
    public StartButton() {
        setText("Start Match");
        setFont(FSkin.getBoldFont(16));
        setForeground(new Color(16, 20, 27));
        setPreferredSize(new Dimension(160, 44));
        setOpaque(false);
        setContentAreaFilled(false);
        setBorder((javax.swing.border.Border) null);
        setBorderPainted(false);
        setFocusPainted(false);
        setRolloverEnabled(true);

        getAccessibleContext().setAccessibleName("Start game");

        addActionListener(e -> {
            setEnabled(false);
            SwingUtilities.invokeLater(() -> setEnabled(true));
        });
    }

    @Override
    protected void paintComponent(final Graphics g) {
        final Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        Color face = new Color(201, 166, 107);

        if (!isEnabled()) {
            face = new Color(48, 54, 65);
        } else if (getModel().isPressed()) {
            face = new Color(161, 129, 73);
        } else if (getModel().isRollover()) {
            face = new Color(226, 197, 142);
        }

        g2.setColor(face);
        g2.fillRoundRect(1, 1, getWidth() - 2,
                getHeight() - 2, 10, 10);

        if (isFocusOwner() && isEnabled()) {
            g2.setColor(new Color(255, 231, 180));
            g2.drawRoundRect(1, 1, getWidth() - 3,
                    getHeight() - 3, 10, 10);
        }

        g2.dispose();
        super.paintComponent(g);
    }
}
