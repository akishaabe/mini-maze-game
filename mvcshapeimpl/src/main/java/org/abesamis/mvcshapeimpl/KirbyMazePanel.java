package org.abesamis.mvcshapeimpl;

import javax.swing.*;
import java.awt.*;

public class KirbyMazePanel extends JPanel {
    private final int[][] maze = {
            {1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1},
            {1,0,0,0,1,0,0,0,0,0,1,0,0,0,0,1},
            {1,0,1,0,1,0,1,1,0,0,1,0,1,0,0,0},
            {1,0,1,0,0,0,0,1,0,0,0,0,1,0,0,1},
            {1,0,1,1,1,1,0,1,1,1,1,0,1,1,0,1},
            {1,0,0,0,0,0,0,1,0,0,0,0,0,0,0,1},
            {1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1},
    };
    private final int tileSize = 95; // slightly bigger than Kirby's radius to fit nicely

    public int getMazeWidth() {
        return maze[0].length;
    }

    public int getMazeHeight() {
        return maze.length;
    }

    public int getTileSize() {
        return tileSize;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw maze only
        for (int row = 0; row < maze.length; row++) {
            for (int col = 0; col < maze[row].length; col++) {
                if (maze[row][col] == 1) g.setColor(Color.DARK_GRAY);
                else g.setColor(Color.LIGHT_GRAY);

                g.fillRect(col * tileSize, row * tileSize, tileSize, tileSize);
                g.setColor(Color.BLACK);
                g.drawRect(col * tileSize, row * tileSize, tileSize, tileSize);
            }
        }
    }
}
