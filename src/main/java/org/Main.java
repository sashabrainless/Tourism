package org;

import org.menu.Menu;

public class Main {
    public static void main(String[] args) {
        Menu menu = new Menu();
        menu.commandRegistration();
        menu.run();
    }
}