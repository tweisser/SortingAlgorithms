package lgh.gui; 

import javax.swing.JButton;
import javax.swing.JPanel;

import lgh.Settings.GUISettings;

public class SideScreen extends JPanel {
    private JButton start = new JButton("Start"); 

    public SideScreen(){
        start.setPreferredSize(GUISettings.BUTTON_START_SIZE);
        setBackground(GUISettings.SIDE_SCREEN_BACKGROUND);
        setPreferredSize(GUISettings.SIDE_SCREEN_SIZE);
        add(start); 

    }
}
