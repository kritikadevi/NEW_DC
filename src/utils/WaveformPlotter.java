package utils;

import java.awt.*;
import javax.swing.*;

public class WaveformPlotter {

    public static void displayWaveform(int[] data, String title) {
        if (data == null || data.length == 0) {
            System.err.println("Waveform data is empty!");
            return;
        }

        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame(title);
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            frame.setSize(800, 400);
            frame.add(new WaveformPanel(data));
            frame.setVisible(true);
        });
    }

    static class WaveformPanel extends JPanel {
        private final int[] data;

        public WaveformPanel(int[] data) {
            this.data = data;
        }
@Override
protected void paintComponent(Graphics g) {
    super.paintComponent(g);
    Graphics2D g2 = (Graphics2D) g;

    int w = getWidth();
    int h = getHeight();
    int mid = h / 2;
    int bitWidth = w / data.length;
    int amp = h / 4;

    g2.setColor(Color.WHITE);
    g2.fillRect(0, 0, w, h);

    g2.setStroke(new BasicStroke(2));
    g2.setColor(Color.BLUE);

    int x = 50;
    int prevY = mid - (data[0] * amp);

    // Draw bit labels and bit separators
    for (int i = 0; i < data.length; i++) {
        int bitX = x + (i * bitWidth);

        // Draw bit value above
        g2.setColor(Color.BLACK);
        g2.drawString(String.valueOf(data[i]), bitX + (bitWidth / 2) - 3, 30);

        // Draw dashed vertical boundary
        float[] dash = {4f, 4f};
        g2.setStroke(new BasicStroke(1, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER, 1, dash, 0));
        g2.setColor(Color.GRAY);
        g2.drawLine(bitX, 40, bitX, h - 40);
    }

    // Reset stroke for waveform
    g2.setStroke(new BasicStroke(2));
    g2.setColor(Color.BLUE);

    // Draw first horizontal bit
    g2.drawLine(x, prevY, x + bitWidth, prevY);

    int xPos = x + bitWidth;

    for (int i = 1; i < data.length; i++) {
        int newY = mid - (data[i] * amp);

        // Vertical transition
        if (newY != prevY)
            g2.drawLine(xPos, prevY, xPos, newY);

        // Horizontal segment
        g2.drawLine(xPos, newY, xPos + bitWidth, newY);

        prevY = newY;
        xPos += bitWidth;
    }

    // Draw baseline
    g2.setColor(Color.BLACK);
    g2.setStroke(new BasicStroke(1));
    g2.drawLine(0, mid, w, mid);

    g2.drawString("Digital Signal Waveform", 10, 20);
}


    }
}
