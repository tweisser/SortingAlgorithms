package lgh.gui; 

import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.BoxLayout;
import javax.swing.JPanel;

import lgh.gui.bardiagram.BarDiagram;
import lgh.Settings.GUISettings;

public class MainScreen extends JPanel {

    private BarDiagram diagram = new BarDiagram(); 
    
    public MainScreen(){
        setBackground(GUISettings.MAIN_SCREEN_BACKGROUND);
        setLayout(new BorderLayout());
        setPreferredSize(GUISettings.MAIN_SCREEN_SIZE);
        this.add(diagram,BorderLayout.CENTER); 
        
    }



}
