package lgh.gui; 

import java.awt.Dimension;
import javax.swing.JPanel;
import lgh.gui.bardiagram.BarDiagram;

public class MainScreen extends JPanel {
    public MainScreen(Gui gui){
        int x = (gui.getx()/10)*9;
        int y = gui.gety();
        setPreferredSize(new Dimension(x, y));
        setBackground(java.awt.Color.WHITE);
        setVisible(true);
        BarDiagram b = new BarDiagram(gui.getx(), gui.gety());
        add(b);
        revalidate();
        repaint();
    
    }



}
