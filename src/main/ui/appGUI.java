package ui;

import javax.swing.*;
import java.awt.*;
import model.Playlist;

public class appGUI extends JFrame {
    //fields 
    private Playlist playlist;
    private JPanel songPanel;

    private appGUI() {

    }

    public static void main(String[] args) {
        new appGUI();
    }

}
