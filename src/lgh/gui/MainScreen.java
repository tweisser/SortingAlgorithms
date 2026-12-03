package lgh.gui; 

import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.BoxLayout;
import javax.swing.JPanel;

import lgh.gui.bardiagram.BarDiagram;

public class MainScreen extends JPanel {

    private BarDiagram diagram = new BarDiagram(); 
    private Dimension d = new Dimension(650,450); 
    
    public MainScreen(){
        setBackground(java.awt.Color.GREEN);
        setLayout(new BorderLayout());
        setPreferredSize(d);
        this.add(diagram,BorderLayout.CENTER); 
        
    }



}
