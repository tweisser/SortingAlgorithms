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
import lgh.gui.buttons.*; 

public class SideScreen extends JPanel {
    private SpeedButton speedButton = new SpeedButton(); 
    private StepCountButton stepCountButton = new StepCountButton(); 
    private SortingAlgorithmSelectorButton selectedAlgorithmButton = new SortingAlgorithmSelectorButton(); 
    private DatasetSelectorButton selectedDatasetButton = new DatasetSelectorButton(); 
    private StartPauseButton statusButton = new StartPauseButton(); 


    public SideScreen(){
        setBackground(GUISettings.SIDE_SCREEN_BACKGROUND);
        setPreferredSize(GUISettings.SIDE_SCREEN_SIZE);
        add(speedButton); 
        add(stepCountButton); 
        add(selectedAlgorithmButton); 
        add(selectedDatasetButton); 
        add(statusButton); 
    }

}
