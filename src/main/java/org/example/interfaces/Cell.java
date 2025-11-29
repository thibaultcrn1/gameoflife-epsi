package org.example.interfaces;

public interface Cell {
    boolean isAlive();
    String getAsString();
    Cell nextGeneration(int neightbours);
}
