package lgh.gui; 

import java.awt.Event;

import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import lgh.Settings.GUISettings;
import lgh.model.DataSet;
import lgh.playback.EventPlayer;
import lgh.playback.EventRecorder;
import lgh.algorithms.SortingAlgorithm;
import lgh.events.CompareEvent;
import lgh.events.SortEvent;

public class SideScreen extends JPanel {
    private JButton start = new JButton("Start"); 

    public SideScreen(){
        start.setPreferredSize(GUISettings.BUTTON_START_SIZE);
        setBackground(GUISettings.SIDE_SCREEN_BACKGROUND);
        setPreferredSize(GUISettings.SIDE_SCREEN_SIZE);
        add(start); 

        start.addActionListener(e -> {
            // Code to be executed when the button is clicked
            if (start.getText().equals("Start")) {
                start.setText("Pause");
            } else {
                start.setText("Start");
            }
        });

    }
}
