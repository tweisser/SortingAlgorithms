package lgh.gui; 

import java.awt.Dimension;
import javax.swing.JPanel;
import lgh.Settings.GUISettings;
import lgh.gui.bardiagram.BarDiagram;

public class MainScreen extends JPanel {
    public MainScreen(Gui gui){
        int x = GUISettings.MAIN_SCREEN_WIDTH;
        int y = GUISettings.MAIN_SCREEN_HEIGHT;
        setPreferredSize(new Dimension(x, y));
        setBackground(java.awt.Color.WHITE);
        setVisible(true);
        BarDiagram b = new BarDiagram(x, y);
        add(b);
        revalidate();
        repaint();
    
    }



}
