package app;

import nezet.Esemenyek;
import nezet.Komponensek;

import javax.swing.*;

public class Program {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            //new Esemenyek().setVisible(true);
            new Komponensek().setVisible(true);
        });
    }
}
