package lgh.gui; 

import java.awt.Dimension;

import javax.swing.JPanel;

public class SideScreen extends JPanel {
    private Dimension d = new Dimension(150,450); 


    public SideScreen(){
        setBackground(java.awt.Color.decode("#15cbb9"));
        setPreferredSize(d);
    }
}
