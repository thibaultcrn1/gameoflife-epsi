package org.example;

import java.io.IOException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() throws IOException {

        //Game clown = new Game("clown.txt");

        //clown.display();
        //clown.play(110);

        Game canon = new Game("canon.txt");

        canon.display();
        canon.play(110);

    }
}
