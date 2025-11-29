package org.example;

import org.example.cells.AliveCell;
import org.example.cells.DeathCell;
import org.example.interfaces.Cell;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Random;

public class Game {

    private int rows;
    private int cols;
    private Cell[][] grid;

    public Game(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        grid = new Cell[rows][cols];

        Random r = new Random();
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                grid[row][col] = r.nextDouble() < 0.2 ?
                        new AliveCell() :
                        new DeathCell();
            }
        }
    }

    public Game(String filename) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(filename));
        String line;

        int rowCount = 0;
        int colCount = 0;

        while ((line = br.readLine()) != null) {
            rowCount++;
            colCount = Math.max(colCount, line.length());
        }
        br.close();

        this.rows = rowCount;
        this.cols = colCount;
        grid = new Cell[rows][cols];

        br = new BufferedReader(new FileReader(filename));
        int row = 0;

        while ((line = br.readLine()) != null) {
            for (int col = 0; col < line.length(); col++) {
                char c = line.charAt(col);
                grid[row][col] = (c == '+') ? new AliveCell() : new DeathCell();
            }

            for (int col = line.length(); col < cols; col++) {
                grid[row][col] = new DeathCell();
            }
            row++;
        }
        br.close();
    }

    public void display() {
        for (int row = 0; row < rows; row++) {
            StringBuilder sb = new StringBuilder();
            for (int col = 0; col < cols; col++) {
                sb.append(grid[row][col].getAsString());
            }
            System.out.println(sb);
        }
        System.out.println();
    }

    private int countNeighbours(int r, int c) {
        int count = 0;

        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (dr == 0 && dc == 0) continue;

                int nr = r + dr;
                int nc = c + dc;

                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols) {
                    if (grid[nr][nc].isAlive()) {
                        count++;
                    }
                }
            }
        }

        return count;
    }

    private void step() {
        Cell[][] next = new Cell[rows][cols];

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                int neighbours = countNeighbours(row, col);
                next[row][col] = grid[row][col].nextGeneration(neighbours);
            }
        }

        grid = next;
    }

    public void play(int cycles) {
        for (int i = 0; i < cycles; i++) {
            step();
            display();

            try {
                Thread.sleep(150);
            } catch (Exception ignored) {}
        }
    }

}
