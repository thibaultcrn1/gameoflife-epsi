package org.example.cells;

import org.example.interfaces.Cell;

public class DeathCell implements Cell {
    @Override
    public boolean isAlive() {
        return false;
    }

    @Override
    public String getAsString() {
        return "-";
    }

    @Override
    public Cell nextGeneration(int neightbours) {
        if (neightbours == 3) {
            return new AliveCell();
        }
        return new DeathCell();
    }
}
