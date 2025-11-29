package org.example.cells;

import org.example.interfaces.Cell;

public class AliveCell implements Cell {
    @Override
    public boolean isAlive() {
        return true;
    }

    @Override
    public String getAsString() {
        return "+";
    }

    @Override
    public Cell nextGeneration(int neightbours) {
        if (neightbours == 2 || neightbours == 3) {
            return new AliveCell();
        }
        return new DeathCell();
    }
}
