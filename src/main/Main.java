package main;

import javax.swing.SwingUtilities;
import ui.BusPassGUI;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new BusPassGUI();
        });
    }
}