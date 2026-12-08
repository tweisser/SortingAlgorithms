package lgh.gui; 

import javax.swing.JPanel;
import lgh.Settings.GUISettings;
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
